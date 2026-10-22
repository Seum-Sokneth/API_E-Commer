package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.request.ProductImageRequest;
import E_commerWeb.E_Commer.dto.response.ProductImageResponse;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductImage;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductImageMapper {

    /**
     * Convert request into ProductImage entities
     */
    public List<ProductImage> toEntity(
            ProductImageRequest request,
            Product product
    ) {

        return request.getImages()
                .stream()
                .map(url -> ProductImage.builder()
                        .imageUrl(String.valueOf(url))
                        .product(product)
                        .build()
                )
                .toList();
    }

    /**
     * Convert ProductImage list into response
     */
    public ProductImageResponse toResponse(
            Long productId,
            List<ProductImage> images
    ) {

        List<ProductImageResponse.ImageResponse> imageResponses =
                images.stream()
                        .map(image ->
                                ProductImageResponse.ImageResponse.builder()
                                        .imageId(image.getImageId())
                                        .imageUrl(image.getImageUrl())
                                        .build()
                        )
                        .toList();

        return ProductImageResponse.builder()
                .productId(productId)
                .images(imageResponses)
                .build();
    }
}