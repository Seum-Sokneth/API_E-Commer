package E_commerWeb.E_Commer.model;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product  extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    @Column(nullable = false, length = 150)
    private String productName;
    @Column(columnDefinition = "TEXT")
    private String productDescription;
    @Column(nullable = false)
    private Double productPrice;

    @Column(nullable = false, unique = true, length = 100)
    private String productSku;

    private String productImage;

    private Integer stock;


    // Product -> Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ProductCategory category;


    // Product -> Inventory
    @OneToOne(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private ProductInventory inventory;

    // ===================================== // Product -> ProductDetail // =====================================
    @OneToOne(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true )
    private ProductDetail productDetail;

    // Product -> ProductImages
    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @Builder.Default
    private List<ProductImage> productImages = new ArrayList<>();
}