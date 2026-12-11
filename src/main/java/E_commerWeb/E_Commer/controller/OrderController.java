package E_commerWeb.E_Commer.controller;


import E_commerWeb.E_Commer.dto.request.OrderRequest;
import E_commerWeb.E_Commer.dto.request.CheckoutRequest;
import E_commerWeb.E_Commer.dto.request.OrderStatusRequest;
import E_commerWeb.E_Commer.dto.response.OrderResponse;

import E_commerWeb.E_Commer.service.sevice.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> checkout(@Valid @RequestBody CheckoutRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.checkout(request));
    }

    @PutMapping("/{id}/delivery-address/{addressId}")
    public ResponseEntity<OrderResponse> selectDeliveryAddress(
            @PathVariable Long id,
            @PathVariable Long addressId
    ) {
        return ResponseEntity.ok(orderService.selectDeliveryAddress(id, addressId));
    }

    @PostMapping("/{id}/confirm")
    public ResponseEntity<OrderResponse> confirm(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.confirm(id));
    }

    @GetMapping("/{id}/tracking")
    public ResponseEntity<OrderResponse> getTracking(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getTracking(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody OrderStatusRequest request
    ) {
        return ResponseEntity.ok(orderService.updateStatus(id, request.getStatus()));
    }


    // CREATE
    @PostMapping
    public ResponseEntity<OrderResponse> create(
            @Valid @RequestBody OrderRequest request
    ) {

        OrderResponse response = orderService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // GET ALL
    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAll() {

        return ResponseEntity.ok(
                orderService.getAll()
        );
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                orderService.getById(id)
        );
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<OrderResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequest request
    ) {

        return ResponseEntity.ok(
                orderService.update(id, request)
        );
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        orderService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
