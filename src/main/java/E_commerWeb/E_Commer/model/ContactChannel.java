package E_commerWeb.E_Commer.model;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "contact_channels")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactChannel extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "platform_icon", nullable = false)
    private String platformIcon; // e.g., "Facebook (Owner)"

    @Column(name = "badge_color_theme")
    private String badgeColorTheme; // e.g., "Blue / Facebook"

    @Column(name = "channel_title", nullable = false)
    private String channelTitle; // e.g., "Facebook Page (Owner)"

    @Column(name = "display_handle_text", nullable = false)
    private String displayHandleText; // e.g., "facebook.com/owner"

    private String targetLinkUrl; // e.g., "https://..."

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "badge_text")
    private String badgeText; // e.g., "Official"

    @Column(name = "action_button_text")
    private String actionButtonText; // e.g., "Connect Now"

    @Column(name = "open_in_new_tab", nullable = false)
    private Boolean openInNewTab;

    @Column(name = "active_and_visible", nullable = false)
    private Boolean activeAndVisible;
}