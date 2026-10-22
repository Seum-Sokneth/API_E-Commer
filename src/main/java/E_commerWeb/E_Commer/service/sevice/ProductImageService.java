package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.ProductImageRequest;
import E_commerWeb.E_Commer.dto.response.ProductImageResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductImageService {

    // Create multiple images
    ProductImageResponse create(ProductImageRequest request);

    // Get one image
    ProductImageResponse getById(Long id);

    // Get all images
    List<ProductImageResponse.ImageResponse> getAll();

    // Get all images by product
    ProductImageResponse getByProductId(Long productId);

    // Update one image
    ProductImageResponse.ImageResponse update(
            Long id,
            MultipartFile image
    );

    // Delete one image
    void delete(Long id);

    // Delete all images of product
    void deleteByProductId(Long productId);
}