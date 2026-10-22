package E_commerWeb.E_Commer.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebsiteSettingRequest {

    @NotBlank(message = "Website name is required")
    private String websiteName;

    private String logoName;

    private String bannerTitle;

    private String bannerDescription;

    private MultipartFile bannerImage;
}
