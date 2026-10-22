package E_commerWeb.E_Commer.service.sevice;



import E_commerWeb.E_Commer.dto.request.ContactChannelRequest;
import E_commerWeb.E_Commer.dto.response.ContactChannelResponse;

import java.util.List;

public interface ContactChannelService {
    ContactChannelResponse createContactChannel(ContactChannelRequest request);
    ContactChannelResponse getContactChannelById(Long id);
    List<ContactChannelResponse> getAllContactChannels();
    ContactChannelResponse updateContactChannel(Long id, ContactChannelRequest request);
    void deleteContactChannel(Long id);
}