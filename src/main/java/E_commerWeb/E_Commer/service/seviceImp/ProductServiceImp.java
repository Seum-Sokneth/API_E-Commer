package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.ProductRequest;
import E_commerWeb.E_Commer.dto.response.ProductResponse;
import E_commerWeb.E_Commer.exception.BadRequestException;
import E_commerWeb.E_Commer.exception.DuplicateResourceException;
import E_commerWeb.E_Commer.exception.FileUploadException;
import E_commerWeb.E_Commer.exception.ResourceNotFoundException;
import E_commerWeb.E_Commer.mapper.ProductResponseMapper;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductCategory;
import E_commerWeb.E_Commer.model.ProductDetail;
import E_commerWeb.E_Commer.repository.CategoryRepository;
import E_commerWeb.E_Commer.repository.ProductRepository;
import E_commerWeb.E_Commer.service.sevice.ProductService;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class ProductServiceImp implements ProductService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ProductResponseMapper productResponseMapper;


    // ========================================
    // CREATE
    // ========================================
    @Override
    @Transactional
    public ProductResponse create(ProductRequest productRequest) {
        // ========================================
        // 1. Validate Request
        // ========================================

        if (productRequest == null) {
            throw new BadRequestException("Product request cannot be null");
        }
        if (productRequest.getProductName() == null || productRequest.getProductName().isBlank()) {
            throw new BadRequestException("Product name is required");
        }
        if (productRequest.getProductPrice() == null || productRequest.getProductPrice() <= 0) {
            throw new BadRequestException("Product price must be greater than 0");
        }
        if (productRequest.getStock() == null || productRequest.getStock() < 0) {
            throw new BadRequestException("Product stock cannot be negative");
        }
        if (productRequest.getProductSku() == null || productRequest.getProductSku().isBlank()) {
            throw new BadRequestException("Product SKU is required");
        }
        if (productRequest.getCategoryId() == null) {throw new BadRequestException("Category ID is required");
        }



        if (productRepository.existsByProductSku(
                productRequest.getProductSku())) {

            throw new DuplicateResourceException(
                    "Product SKU already exists: "
                            + productRequest.getProductSku()
            );
        }
        // Find Category
        ProductCategory category = categoryRepository
                .findById(productRequest.getCategoryId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Category not found with id: "
                                        + productRequest.getCategoryId()
                        )
                );

        // Create Product
        Product product = Product.builder()
                .productName(productRequest.getProductName())
                .productDescription(productRequest.getProductDescription())
                .productPrice(productRequest.getProductPrice())
                .productSku(productRequest.getProductSku())
                .stock(productRequest.getStock())
                .category(category)
                .build();

        // Product Image
        MultipartFile image = productRequest.getProductImage();
        if (image != null && !image.isEmpty()) {
            try {
                String fileName = image.getOriginalFilename();
                Path path = Paths.get("uploads", fileName);
                Files.createDirectories(path.getParent());
                Files.copy(
                        image.getInputStream(),
                        path,
                        StandardCopyOption.REPLACE_EXISTING
                );

                product.setProductImage(fileName);

            } catch (IOException e) {
                throw new RuntimeException("Failed to upload image", e);
            }
        }

        // Create Product Detail
        ProductDetail productDetail = ProductDetail.builder()
                .brand(productRequest.getBrand())
                .model(productRequest.getModel())
                .color(productRequest.getColor())
                .ram(productRequest.getRam())
                .gpu(productRequest.getGpu())
                .cpu(productRequest.getCpu())
                .specifications(productRequest.getSpecifications())
                .product(product)
                .build();

        // Connect both sides
        product.setProductDetail(productDetail);
        // Save Product
        Product savedProduct = productRepository.save(product);

        // Entity -> Response
        return productResponseMapper.toResponse(savedProduct);
    }


    // ========================================
    // UPDATE
    // ========================================
    @Override
    public ProductResponse update(ProductRequest productRequest, Long id) {

        System.out.println("Product ID = " + id);
        System.out.println("Category ID = " + productRequest.getCategoryId());

        // 1. Find Product
        Product product = productRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id
                        )
                );

        // 2. Check Category ID
        if (productRequest.getCategoryId() == null) {
            throw new BadRequestException(
                    "Category ID is required"
            );
        }

        // 3. Find Category
        ProductCategory category = categoryRepository
                .findById(productRequest.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: "
                                        + productRequest.getCategoryId()
                        )
                );
        // 4. Update Product
        product.setProductName(productRequest.getProductName());
        product.setProductDescription(productRequest.getProductDescription());
        product.setProductPrice(productRequest.getProductPrice());
        product.setProductSku(productRequest.getProductSku());
        product.setStock(productRequest.getStock());
        product.setCategory(category);

        // 5. Product Image
        MultipartFile image = productRequest.getProductImage();

        if (image != null && !image.isEmpty()) {
            try {
                String fileName = image.getOriginalFilename();

                Path path = Paths.get("uploads", fileName);

                Files.createDirectories(path.getParent());

                Files.copy(
                        image.getInputStream(),
                        path,
                        StandardCopyOption.REPLACE_EXISTING
                );

                product.setProductImage(fileName);

            } catch (IOException e) {
                throw new FileUploadException("Failed to upload image", e);
            }
        }

        // 6. Product Detail
        ProductDetail productDetail = product.getProductDetail();

        if (productDetail == null) {

            productDetail = ProductDetail.builder()
                    .product(product)
                    .build();

            product.setProductDetail(productDetail);
        }

        productDetail.setBrand(productRequest.getBrand());
        productDetail.setModel(productRequest.getModel());
        productDetail.setColor(productRequest.getColor());
        productDetail.setRam(productRequest.getRam());
        productDetail.setGpu(productRequest.getGpu());
        productDetail.setCpu(productRequest.getCpu());
        productDetail.setSpecifications(
                productRequest.getSpecifications()
        );

        // 7. Save
        Product updatedProduct = productRepository.save(product);

        // 8. Entity -> Response
        return productResponseMapper.toResponse(updatedProduct);
    }

    // ========================================
    // GET ALL
    // ========================================

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAll() {

        return productRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(productResponseMapper::toResponse)
                .toList();
    }


    // ========================================
    // GET BY ID
    // ========================================

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getId(Long id) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id  Jm: " + id
                        )
                );

        return productResponseMapper.toResponse(product);
    }


    // ========================================
    // DELETE
    // ========================================

    @Override
    public void delete(Long id) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id
                        )
                );
        product.setDeletedAt(LocalDateTime.now());
        productRepository.save(product);
    }
}

