package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.DeliveryAddressRequest;
import E_commerWeb.E_Commer.dto.response.DeliveryAddressResponse;

import java.util.List;

public interface DeliveryAddressService {

    DeliveryAddressResponse createAddress(DeliveryAddressRequest request);

    DeliveryAddressResponse getAddressById(Long addressId);

    List<DeliveryAddressResponse> getAddressesByCustomerId(Long customerId);

    List<DeliveryAddressResponse> getAllAddresses();

    DeliveryAddressResponse updateAddress(Long addressId, DeliveryAddressRequest request);

    void deleteAddress(Long addressId);
}