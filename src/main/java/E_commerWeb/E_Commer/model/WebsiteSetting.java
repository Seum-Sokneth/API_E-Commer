package E_commerWeb.E_Commer.model;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "website_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WebsiteSetting extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long settingId;

    @Column(nullable = false, length = 150)
    private String websiteName;

    @Column(length = 255)
    private String logoName;

    @Column(length = 255)
    private String bannerTitle;

    @Column(columnDefinition = "TEXT")
    private String bannerDescription;

    @Column(length = 500)
    private String bannerImage;
}