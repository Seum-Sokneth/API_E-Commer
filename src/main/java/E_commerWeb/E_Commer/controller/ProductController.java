package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.ProductRequest;
import E_commerWeb.E_Commer.dto.response.ProductResponse;
import E_commerWeb.E_Commer.service.sevice.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/product")
@Tag(name = "Product Controller", description = "Endpoints for managing product catalog and operations")
public class ProductController {

    private final ProductService productService;

    @Operation(
            summary = "Create a new product",
            description = "Creates a new product using multipart form data (supports file/image uploads)."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Product created successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid request payload or validation error", content = @Content)
    })
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProductResponse> create(@ModelAttribute ProductRequest productRequest) {
        ProductResponse productResponse = productService.create(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(productResponse);
    }

    @Operation(
            summary = "Get all products",
            description = "Retrieves a list of all products currently available in the system."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of products"
    )
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {
        List<ProductResponse> productResponse = productService.getAll();
        return ResponseEntity.ok(productResponse);
    }

    @Operation(
            summary = "Get product by ID",
            description = "Retrieves details of a specific product by its unique ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product found",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))
            ),
            @ApiResponse(responseCode = "404", description = "Product not found", content = @Content)
    })

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getId(
            @Parameter(description = "Unique ID of the product to retrieve", example = "1")
            @PathVariable Long id) {
        ProductResponse productResponse = productService.getId(id);
        return ResponseEntity.ok(productResponse);
    }

    @Operation(
            summary = "Update an existing product",
            description = "Updates details of an existing product by its ID using multipart form data."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Product updated successfully",
                    content = @Content(schema = @Schema(implementation = ProductResponse.class))
            ),
            @ApiResponse(responseCode = "404", description = "Product to update was not found", content = @Content)
    })


    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ProductResponse> update(
            @ModelAttribute ProductRequest productRequest,
            @Parameter(description = "Unique ID of the product to update", example = "1")
            @PathVariable Long id) {
        ProductResponse productResponse = productService.update(productRequest, id);
        return ResponseEntity.ok(productResponse);
    }

    @Operation(
            summary = "Delete a product",
            description = "Deletes a product permanently from the system by its ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Product to delete was not found", content = @Content)
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @Parameter(description = "Unique ID of the product to delete", example = "1")
            @PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok("Deleted Successfully");
    }
}