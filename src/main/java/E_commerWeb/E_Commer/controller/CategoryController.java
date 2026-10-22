package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.ProductCategoryRequest;
import E_commerWeb.E_Commer.dto.response.ProductCategoryResponse;
import E_commerWeb.E_Commer.service.sevice.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/category")
public class CategoryController {

    private final CategoryService categoryService;

    // POST /api/category
    @PostMapping
    public ResponseEntity<ProductCategoryResponse> create(
            @Valid @RequestBody ProductCategoryRequest productCategoryRequest
    ) {
        ProductCategoryResponse response =
                categoryService.create(productCategoryRequest);

        return ResponseEntity.ok(response);
    }

    // GET /api/category
    @GetMapping
    public ResponseEntity<List<ProductCategoryResponse>> getAll() {

        List<ProductCategoryResponse> categoryResponse =
                categoryService.getAll();

        return ResponseEntity.ok(categoryResponse);
    }

    // GET /api/category/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProductCategoryResponse> getId(
            @PathVariable Long id
    ) {
        ProductCategoryResponse response =
                categoryService.getId(id);

        return ResponseEntity.ok(response);
    }

    // PUT /api/category/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ProductCategoryResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ProductCategoryRequest productCategoryRequest
    ) {
        ProductCategoryResponse response =
                categoryService.update(productCategoryRequest, id);

        return ResponseEntity.ok(response);
    }

    // DELETE /api/category/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id
    ) {
        categoryService.delete(id);

        return ResponseEntity.ok("Deleted Successfully");
    }
}