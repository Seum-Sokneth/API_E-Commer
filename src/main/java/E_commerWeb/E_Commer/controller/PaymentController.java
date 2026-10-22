package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.PaymentRequest;
import E_commerWeb.E_Commer.dto.response.PaymentResponse;

import E_commerWeb.E_Commer.service.sevice.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;


    // CREATE
    @PostMapping
    public ResponseEntity<PaymentResponse> create(
            @Valid @ModelAttribute PaymentRequest request
    ) {

        PaymentResponse response = paymentService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // GET ALL
    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getAll() {

        return ResponseEntity.ok(
                paymentService.getAll()
        );
    }


    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                paymentService.getById(id)
        );
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody PaymentRequest request
    ) {

        return ResponseEntity.ok(
                paymentService.update(id, request)
        );
    }


    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id
    ) {

        paymentService.delete(id);

        return ResponseEntity.ok("Delete SuccessFully");
    }
}