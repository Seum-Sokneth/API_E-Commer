package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.ProductImageRequest;
import E_commerWeb.E_Commer.dto.response.ProductImageResponse;
import E_commerWeb.E_Commer.exception.FileUploadException;
import E_commerWeb.E_Commer.exception.ResourceNotFoundException;
import E_commerWeb.E_Commer.service.sevice.ProductImageService;

import E_commerWeb.E_Commer.mapper.ProductImageMapper;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductImage;
import E_commerWeb.E_Commer.repository.ProductImageRepository;
import E_commerWeb.E_Commer.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductImageServiceImp implements ProductImageService {

    private final ProductImageRepository productImageRepository;
    private final ProductRepository productRepository;
    private final ProductImageMapper productImageMapper;


    // =========================================================
    // CREATE MULTIPLE IMAGES
    // =========================================================

    @Override
    public ProductImageResponse create(ProductImageRequest request) {

        // 1. ស្វែងរក Product
        Product product = productRepository
                .findById(request.getProductId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: "
                                        + request.getProductId()
                        )
                );


        if (request.getImages() == null || request.getImages().isEmpty()) {
            throw new RuntimeException("At least one image is required");
        }

        List<ProductImage> images = new ArrayList<>();

        // 3. Upload រូបភាពច្រើន
        for (MultipartFile image : request.getImages()) {

            if (image == null || image.isEmpty()) {
                continue;
            }

            try {

                String fileName = image.getOriginalFilename();

                if (fileName == null || fileName.isBlank()) {
                    throw new RuntimeException("Invalid image file");
                }

                // ការពារ filename ដែលមាន path មិនត្រឹមត្រូវ
                fileName = Paths.get(fileName)
                        .getFileName()
                        .toString();

                Path path = Paths.get("uploads", fileName);

                // បង្កើត Folder uploads
                Files.createDirectories(path.getParent());

                // Save រូបភាពទៅក្នុង uploads
                Files.copy(
                        image.getInputStream(),
                        path,
                        StandardCopyOption.REPLACE_EXISTING
                );

                // បង្កើត ProductImage Entity
                ProductImage productImage = ProductImage.builder()
                        .imageUrl("/uploads/" + fileName)
                        .product(product)
                        .build();

                images.add(productImage);

            } catch (IOException e) {

                throw new FileUploadException(
                        "Failed to upload image: "
                                + image.getOriginalFilename(),
                        e
                );
            }
        }

        // 4. ពិនិត្យថាមានរូបភាពដែល Upload បានឬអត់
        if (images.isEmpty()) {
            throw new RuntimeException("No valid images were uploaded");
        }

        // 5. Save រូបភាពទាំងអស់ទៅ Database
        List<ProductImage> savedImages =
                productImageRepository.saveAll(images);

        // 6. Return Response
        return productImageMapper.toResponse(
                product.getProductId(),
                savedImages
        );
    }

    // =========================================================
    // GET IMAGE BY ID
    // =========================================================

    @Override
    public ProductImageResponse getById(Long id) {

        ProductImage image =
                productImageRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product image not found with id: "
                                                + id
                                )
                        );

        return productImageMapper.toResponse(
                image.getProduct().getProductId(),
                List.of(image)
        );
    }


    // =========================================================
    // GET ALL IMAGES
    // =========================================================

    @Override
    public List<ProductImageResponse.ImageResponse> getAll() {

        return productImageRepository.findAll()
                .stream()
                .map(image ->
                        ProductImageResponse.ImageResponse.builder()
                                .imageId(image.getImageId())
                                .imageUrl(image.getImageUrl())
                                .build()
                )
                .toList();
    }


    // =========================================================
    // GET ALL IMAGES BY PRODUCT
    // =========================================================

    @Override
    public ProductImageResponse getByProductId(Long productId) {

        // Check product exists
        Product product =
                productRepository.findById(productId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product not found with id: "
                                                + productId
                                )
                        );

        // Get images
        List<ProductImage> images =
                productImageRepository
                        .findByProduct_ProductId(productId);

        return productImageMapper.toResponse(
                product.getProductId(),
                images
        );
    }


    // =========================================================
    // UPDATE ONE IMAGE
    // =========================================================

    @Override
    public ProductImageResponse.ImageResponse update(
            Long id,
            MultipartFile imageUrl
    ) {

        // 1. Find existing ProductImage
        ProductImage productImage =
                productImageRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Product image not found with id: " + id
                                )
                        );

        // 2. Check uploaded image
        if (imageUrl == null || imageUrl.isEmpty()) {
            throw new RuntimeException("Image is required");
        }

        try {

            // 3. Get original filename
            String fileName = imageUrl.getOriginalFilename();

            if (fileName == null || fileName.isBlank()) {
                throw new RuntimeException("Invalid image file");
            }

            // 4. Prevent path traversal
            fileName = Paths.get(fileName)
                    .getFileName()
                    .toString();

            // 5. Create upload path
            Path path = Paths.get("uploads", fileName);

            // 6. Create uploads folder
            Files.createDirectories(path.getParent());

            // 7. Save new image
            Files.copy(
                    imageUrl.getInputStream(),
                    path,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // 8. Update image URL
            productImage.setImageUrl("/uploads/" + fileName);

            // 9. Save database
            ProductImage updated =
                    productImageRepository.save(productImage);

            // 10. Return response
            return ProductImageResponse.ImageResponse.builder()
                    .imageId(updated.getImageId())
                    .imageUrl(updated.getImageUrl())
                    .build();

        } catch (IOException e) {

            throw new FileUploadException(
                    "Failed to upload image",
                    e
            );
        }
    }


    // =========================================================
    // DELETE ONE IMAGE
    // =========================================================

    @Override
    public void delete(Long id) {

        ProductImage image =
                productImageRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Product image not found with id: "
                                                + id
                                )
                        );

        productImageRepository.delete(image);
    }


    // =========================================================
    // DELETE ALL IMAGES BY PRODUCT
    // =========================================================

    @Override
    public void deleteByProductId(Long productId) {

        // Check product
        productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found with id: "
                                        + productId
                        )
                );

        List<ProductImage> images =
                productImageRepository
                        .findByProduct_ProductId(productId);

        productImageRepository.deleteAll(images);
    }
}