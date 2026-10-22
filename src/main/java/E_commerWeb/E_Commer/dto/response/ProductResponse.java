package E_commerWeb.E_Commer.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Response payload representing complete product details")
public class ProductResponse {

    @Schema(description = "Unique identifier of the product", example = "101")
    private Long productId;

    @Schema(description = "Name of the product", example = "MacBook Pro 16")
    private String productName;

    @Schema(description = "Detailed description of the product", example = "High-performance laptop for professionals")
    private String productDescription;

    @Schema(description = "Price of the product in USD", example = "2499.99")
    private Double productPrice;

    @Schema(description = "Stock Keeping Unit (SKU) code", example = "SKU-MBP16-2026")
    private String productSku;

    @Schema(description = "URL path or filename of the product image", example = "images/products/mbp16.png")
    private String productImage;

    @Schema(description = "Available quantity in stock", example = "45")
    private Integer stock;


    // =========================
    // Category
    // =========================

    @Schema(description = "Unique identifier of the associated category", example = "10")
    private Long categoryId;

    @Schema(description = "Name of the associated category", example = "Laptops")
    private String categoryName;


    // =========================
    // Product Detail
    // =========================

    @Schema(description = "Unique identifier of the product specification details", example = "501")
    private Long detailId;

    @Schema(description = "Brand or manufacturer name", example = "Apple")
    private String brand;

    @Schema(description = "Model designation", example = "M3 Max")
    private String model;

    @Schema(description = "Color variant", example = "Space Black")
    private String color;

    @Schema(description = "RAM capacity in GB", example = "36.0")
    private Double ram;

    @Schema(description = "Graphics processing unit specifications", example = "30-core GPU")
    private String gpu;

    @Schema(description = "Central processing unit specifications", example = "14-core CPU")
    private String cpu;

    @Schema(description = "Additional technical specifications in JSON or text format", example = "1TB SSD Storage, Liquid Retina XDR display")
    private String specifications;


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;
}