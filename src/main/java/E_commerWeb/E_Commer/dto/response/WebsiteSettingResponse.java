package E_commerWeb.E_Commer.dto.response;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebsiteSettingResponse {

    private Long settingId;

    private String websiteName;

    private String logoName;

    private String bannerTitle;

    private String bannerDescription;

    private String bannerImage;
}