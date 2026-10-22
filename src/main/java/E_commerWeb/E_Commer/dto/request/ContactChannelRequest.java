package E_commerWeb.E_Commer.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ContactChannelRequest { // Removed "extends BaseEntity"

    @NotBlank(message = "Platform/Icon is required")
    private String platformIcon;

    private String badgeColorTheme;

    @NotBlank(message = "Channel Title is required")
    private String channelTitle;

    @NotBlank(message = "Display Handle/Text is required")
    private String displayHandleText;

    @NotBlank(message = "Target Link/URL is required")
    private String targetLinkUrl;

    private String description;

    private String badgeText;

    private String actionButtonText;

    @NotNull(message = "Open in New Tab selection is required")
    private Boolean openInNewTab;

    @NotNull(message = "Active & Visible selection is required")
    private Boolean activeAndVisible;
}