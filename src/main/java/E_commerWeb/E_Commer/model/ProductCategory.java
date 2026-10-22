package E_commerWeb.E_Commer.model;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import E_commerWeb.E_Commer.enums.CategoryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "product_categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductCategory  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    @Column(nullable = false, length = 100)
    private String categoryName;

    private String categoryTitle;
    private double stock;

    @Enumerated(EnumType.STRING)
    private CategoryStatus status;
    @Column(length = 100)
    private String categoryType;


    // Category -> Products
    @OneToMany(mappedBy = "category")
    private List<Product> products;
}