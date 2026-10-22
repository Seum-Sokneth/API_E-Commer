package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.DeliveryAddressRequest;
import E_commerWeb.E_Commer.dto.response.DeliveryAddressResponse;
import E_commerWeb.E_Commer.service.sevice.DeliveryAddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delivery-addresses")
@RequiredArgsConstructor
public class DeliveryAddressController {

    private final DeliveryAddressService addressService;

    @PostMapping
    public ResponseEntity<DeliveryAddressResponse> createAddress(@Valid @RequestBody DeliveryAddressRequest request) {
        DeliveryAddressResponse response = addressService.createAddress(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAddressResponse> getAddressById(@PathVariable("id") Long addressId) {
        DeliveryAddressResponse response = addressService.getAddressById(addressId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<DeliveryAddressResponse>> getAddressesByCustomerId(@PathVariable Long customerId) {
        List<DeliveryAddressResponse> response = addressService.getAddressesByCustomerId(customerId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<DeliveryAddressResponse>> getAllAddresses() {
        List<DeliveryAddressResponse> response = addressService.getAllAddresses();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliveryAddressResponse> updateAddress(
            @PathVariable("id") Long addressId,
            @Valid @RequestBody DeliveryAddressRequest request) {
        DeliveryAddressResponse response = addressService.updateAddress(addressId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable("id") Long addressId) {
        addressService.deleteAddress(addressId);
        return ResponseEntity.noContent().build();
    }
}