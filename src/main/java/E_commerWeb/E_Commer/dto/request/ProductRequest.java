
package E_commerWeb.E_Commer.dto.request;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest extends BaseEntity {

    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name must not exceed 150 characters")
    private String productName;

    private String productDescription;

    @NotNull(message = "Product price is required")
    @PositiveOrZero(message = "Product price cannot be negative")
    private Double productPrice;

    @NotBlank(message = "Product SKU is required")
    @Size(max = 100, message = "Product SKU must not exceed 100 characters")
    private String productSku;

    private MultipartFile productImage;

    @NotNull(message = "Category is required")
    private Long categoryId;

    private Integer stock;


    // =========================
    // Product Detail
    // =========================

    private String brand;

    private String model;

    private String color;

    private Double ram;

    private String cpu;

    private String gpu;

    private String specifications;
}

