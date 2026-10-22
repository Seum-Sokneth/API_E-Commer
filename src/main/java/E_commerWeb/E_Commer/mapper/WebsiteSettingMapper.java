package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.response.WebsiteSettingResponse;
import E_commerWeb.E_Commer.model.WebsiteSetting;
import org.springframework.stereotype.Component;

@Component
public class WebsiteSettingMapper {

    public WebsiteSettingResponse toResponse(WebsiteSetting setting) {

        if (setting == null) {
            return null;
        }

        return WebsiteSettingResponse.builder()
                .settingId(setting.getSettingId())
                .websiteName(setting.getWebsiteName())
                .logoName(setting.getLogoName())
                .bannerTitle(setting.getBannerTitle())
                .bannerDescription(setting.getBannerDescription())
                .bannerImage(setting.getBannerImage())
                .build();
    }
}
