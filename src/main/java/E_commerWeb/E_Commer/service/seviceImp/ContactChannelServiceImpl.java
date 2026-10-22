package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.ContactChannelRequest;
import E_commerWeb.E_Commer.dto.response.ContactChannelResponse;
import E_commerWeb.E_Commer.model.ContactChannel;
import E_commerWeb.E_Commer.repository.ContactChannelRepository;
import E_commerWeb.E_Commer.service.sevice.ContactChannelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContactChannelServiceImpl implements ContactChannelService {

    private final ContactChannelRepository contactChannelRepository;

    @Override
    public ContactChannelResponse createContactChannel(ContactChannelRequest request) {
        ContactChannel contactChannel = ContactChannel.builder()
                .platformIcon(request.getPlatformIcon())
                .badgeColorTheme(request.getBadgeColorTheme())
                .channelTitle(request.getChannelTitle())
                .displayHandleText(request.getDisplayHandleText())
                .targetLinkUrl(request.getTargetLinkUrl())
                .description(request.getDescription())
                .badgeText(request.getBadgeText())
                .actionButtonText(request.getActionButtonText())
                .openInNewTab(request.getOpenInNewTab())
                .activeAndVisible(request.getActiveAndVisible())
                .build();

        ContactChannel saved = contactChannelRepository.save(contactChannel);
        return mapToResponse(saved);
    }

    @Override
    public ContactChannelResponse getContactChannelById(Long id) {
        ContactChannel contactChannel = contactChannelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact Channel not found with id: " + id));
        return mapToResponse(contactChannel);
    }

    @Override
    public List<ContactChannelResponse> getAllContactChannels() {
        return contactChannelRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ContactChannelResponse updateContactChannel(Long id, ContactChannelRequest request) {
        ContactChannel contactChannel = contactChannelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact Channel not found with id: " + id));

        contactChannel.setPlatformIcon(request.getPlatformIcon());
        contactChannel.setBadgeColorTheme(request.getBadgeColorTheme());
        contactChannel.setChannelTitle(request.getChannelTitle());
        contactChannel.setDisplayHandleText(request.getDisplayHandleText());
        contactChannel.setTargetLinkUrl(request.getTargetLinkUrl());
        contactChannel.setDescription(request.getDescription());
        contactChannel.setBadgeText(request.getBadgeText());
        contactChannel.setActionButtonText(request.getActionButtonText());
        contactChannel.setOpenInNewTab(request.getOpenInNewTab());
        contactChannel.setActiveAndVisible(request.getActiveAndVisible());

        ContactChannel updated = contactChannelRepository.save(contactChannel);
        return mapToResponse(updated);
    }

    @Override
    public void deleteContactChannel(Long id) {
        ContactChannel contactChannel = contactChannelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact Channel not found with id: " + id));
        contactChannelRepository.delete(contactChannel);
    }

    private ContactChannelResponse mapToResponse(ContactChannel entity) {
        return ContactChannelResponse.builder()
                .id(entity.getId())
                .platformIcon(entity.getPlatformIcon())
                .badgeColorTheme(entity.getBadgeColorTheme())
                .channelTitle(entity.getChannelTitle())
                .displayHandleText(entity.getDisplayHandleText())
                .targetLinkUrl(entity.getTargetLinkUrl())
                .description(entity.getDescription())
                .badgeText(entity.getBadgeText())
                .actionButtonText(entity.getActionButtonText())
                .openInNewTab(entity.getOpenInNewTab())
                .activeAndVisible(entity.getActiveAndVisible())
                .build();
    }
}
