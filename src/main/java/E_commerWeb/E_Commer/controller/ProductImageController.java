package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.ProductImageRequest;
import E_commerWeb.E_Commer.dto.response.ProductImageResponse;
import E_commerWeb.E_Commer.service.sevice.ProductImageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-images")
@RequiredArgsConstructor
public class ProductImageController {

    private final ProductImageService productImageService;


    // =========================================================
    // CREATE MULTIPLE IMAGES
    // =========================================================

    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ProductImageResponse> create(
            @Valid @ModelAttribute ProductImageRequest request
    ) {

        ProductImageResponse response =
                productImageService.create(request);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // GET IMAGE BY ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<ProductImageResponse> getById(
            @PathVariable Long id
    ) {

        ProductImageResponse response =
                productImageService.getById(id);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // GET ALL IMAGES
    // =========================================================

    @GetMapping
    public ResponseEntity<List<ProductImageResponse.ImageResponse>> getAll() {

        List<ProductImageResponse.ImageResponse> response =
                productImageService.getAll();

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // GET ALL IMAGES BY PRODUCT
    // =========================================================

    @GetMapping("/product/{productId}")
    public ResponseEntity<ProductImageResponse> getByProductId(
            @PathVariable Long productId
    ) {

        ProductImageResponse response =
                productImageService.getByProductId(productId);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // UPDATE ONE IMAGE
    // =========================================================

    @PutMapping(
            value = "/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ProductImageResponse.ImageResponse> update(
            @PathVariable Long id,
            @RequestPart("image") org.springframework.web.multipart.MultipartFile image
    ) {

        ProductImageResponse.ImageResponse response =
                productImageService.update(id, image);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // DELETE ONE IMAGE
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        productImageService.delete(id);

        return ResponseEntity.noContent().build();
    }


    // =========================================================
    // DELETE ALL IMAGES BY PRODUCT
    // =========================================================

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<Void> deleteByProductId(
            @PathVariable Long productId
    ) {

        productImageService.deleteByProductId(productId);

        return ResponseEntity.noContent().build();
    }
}
