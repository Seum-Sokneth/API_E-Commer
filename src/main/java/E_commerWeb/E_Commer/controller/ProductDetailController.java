package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.ProductDetailRequest;
import E_commerWeb.E_Commer.dto.response.ProductDetailResponse;
import E_commerWeb.E_Commer.service.sevice.ProductDetailService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-details")
@RequiredArgsConstructor
public class ProductDetailController {

    private final ProductDetailService productDetailService;


    // =========================================================
    // CREATE PRODUCT DETAIL
    // =========================================================

    @PostMapping("/product/{productId}")
    public ResponseEntity<ProductDetailResponse> create(
            @PathVariable Long productId,
            @Valid @RequestBody ProductDetailRequest request
    ) {

        ProductDetailResponse response =
                productDetailService.create(productId, request);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // UPDATE PRODUCT DETAIL
    // =========================================================

    @PutMapping("/{id}")
    public ResponseEntity<ProductDetailResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ProductDetailRequest request
    ) {

        ProductDetailResponse response =
                productDetailService.update(id, request);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // GET PRODUCT DETAIL BY ID
    // =========================================================

    @GetMapping("/{id}")
    public ResponseEntity<ProductDetailResponse> getById(
            @PathVariable Long id
    ) {

        ProductDetailResponse response =
                productDetailService.getById(id);

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // GET ALL PRODUCT DETAILS
    // =========================================================

    @GetMapping
    public ResponseEntity<List<ProductDetailResponse>> getAll() {

        List<ProductDetailResponse> response =
                productDetailService.getAll();

        return ResponseEntity.ok(response);
    }


    // =========================================================
    // DELETE PRODUCT DETAIL
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        productDetailService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
