package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.CartRequest;
import E_commerWeb.E_Commer.dto.response.CartResponse;
import E_commerWeb.E_Commer.service.sevice.CartService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@AllArgsConstructor
public class CartController {

    private final CartService cartService;

    // CREATE
    @PostMapping
    public ResponseEntity<CartResponse> create(
            @Valid @RequestBody CartRequest request
    ) {
        CartResponse response = cartService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<CartResponse> getById(
            @PathVariable Long id
    ) {
        CartResponse response = cartService.getById(id);

        return ResponseEntity.ok(response);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<CartResponse>> getAll() {

        List<CartResponse> response = cartService.getAll();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<CartResponse>> getByCustomerId(@PathVariable Long customerId) {
        return ResponseEntity.ok(cartService.getByCustomerId(customerId));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<CartResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CartRequest request
    ) {
        CartResponse response = cartService.update(id, request);

        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        cartService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
