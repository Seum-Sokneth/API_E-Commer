package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.response.ProductResponse;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductDetail;
import org.springframework.stereotype.Component;

@Component
public class ProductResponseMapper {

    public ProductResponse toResponse(Product product) {

        ProductDetail detail = product.getProductDetail();

        return ProductResponse.builder()

                // Product
                .productId(product.getProductId())
                .productName(product.getProductName())
                .productDescription(product.getProductDescription())
                .productPrice(product.getProductPrice())
                .productSku(product.getProductSku())
                .productImage(product.getProductImage())
                .stock(product.getStock())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())

                // Category
                .categoryId(product.getCategory() != null ? product.getCategory().getCategoryId() : null)
                .categoryName(product.getCategory() != null ? product.getCategory().getCategoryName() : null)

                // Product Detail
                .detailId(detail != null ? detail.getDetailId() : null)
                .brand(detail != null ? detail.getBrand() : null)
                .model(detail != null ? detail.getModel() : null)
                .color(detail != null ? detail.getColor() : null)
                .ram(detail != null ? detail.getRam() : null)
                .cpu(detail != null ? detail.getCpu() : null)
                .gpu(detail != null ? detail.getGpu(): null)
                .specifications(detail != null ? detail.getSpecifications() : null)
                .build();
    }
}
