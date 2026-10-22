package E_commerWeb.E_Commer.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContactChannelResponse {

    private Long id;
    private String platformIcon;
    private String badgeColorTheme;
    private String channelTitle;
    private String displayHandleText;
    private String targetLinkUrl;
    private String description;
    private String badgeText;
    private String actionButtonText;
    private Boolean openInNewTab;
    private Boolean activeAndVisible;
}