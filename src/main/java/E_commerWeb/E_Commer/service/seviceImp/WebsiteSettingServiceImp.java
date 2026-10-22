package E_commerWeb.E_Commer.service.seviceImp;
import E_commerWeb.E_Commer.dto.request.WebsiteSettingRequest;
import E_commerWeb.E_Commer.dto.response.WebsiteSettingResponse;
import E_commerWeb.E_Commer.mapper.WebsiteSettingMapper;
import E_commerWeb.E_Commer.model.WebsiteSetting;
import E_commerWeb.E_Commer.repository.WebsiteSettingRepository;
import E_commerWeb.E_Commer.service.sevice.WebsiteSettingService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WebsiteSettingServiceImp implements WebsiteSettingService {

    private final WebsiteSettingRepository websiteSettingRepository;
    private final WebsiteSettingMapper websiteSettingMapper;

    private final String uploadDirectory = "uploads/banners/";

    @Override
    public WebsiteSettingResponse create(WebsiteSettingRequest request) {

        WebsiteSetting setting = new WebsiteSetting();

        setting.setWebsiteName(request.getWebsiteName());
        setting.setLogoName(request.getLogoName());
        setting.setBannerTitle(request.getBannerTitle());
        setting.setBannerDescription(request.getBannerDescription());

        if (request.getBannerImage() != null
                && !request.getBannerImage().isEmpty()) {

            String imagePath = saveImage(request.getBannerImage());

            setting.setBannerImage(imagePath);
        }

        WebsiteSetting saved =
                websiteSettingRepository.save(setting);

        return websiteSettingMapper.toResponse(saved);
    }

    @Override
    public WebsiteSettingResponse getById(Long id) {

        WebsiteSetting setting =
                websiteSettingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Website setting not found with id: " + id
                                )
                        );

        return websiteSettingMapper.toResponse(setting);
    }

    @Override
    public List<WebsiteSettingResponse> getAll() {

        return websiteSettingRepository.findAll()
                .stream()
                .map(websiteSettingMapper::toResponse)
                .toList();
    }

    @Override
    public WebsiteSettingResponse update(
            Long id,
            WebsiteSettingRequest request
    ) {

        WebsiteSetting setting =
                websiteSettingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Website setting not found with id: " + id
                                )
                        );

        setting.setWebsiteName(request.getWebsiteName());
        setting.setLogoName(request.getLogoName());
        setting.setBannerTitle(request.getBannerTitle());
        setting.setBannerDescription(request.getBannerDescription());

        if (request.getBannerImage() != null
                && !request.getBannerImage().isEmpty()) {

            String imagePath = saveImage(request.getBannerImage());

            setting.setBannerImage(imagePath);
        }

        WebsiteSetting updated =
                websiteSettingRepository.save(setting);

        return websiteSettingMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {

        WebsiteSetting setting =
                websiteSettingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Website setting not found with id: " + id
                                )
                        );

        websiteSettingRepository.delete(setting);
    }

    private String saveImage(MultipartFile file) {

        try {

            Path uploadPath =
                    Paths.get(uploadDirectory);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalFilename =
                    file.getOriginalFilename();

            String extension = "";

            if (originalFilename != null
                    && originalFilename.contains(".")) {

                extension =
                        originalFilename.substring(
                                originalFilename.lastIndexOf(".")
                        );
            }

            String fileName =
                    UUID.randomUUID() + extension;

            Path filePath =
                    uploadPath.resolve(fileName);

            Files.copy(
                    file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING
            );

            return "/uploads/banners/" + fileName;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to save banner image",
                    e
            );
        }
    }
}