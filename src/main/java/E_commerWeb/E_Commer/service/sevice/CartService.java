package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.CartRequest;
import E_commerWeb.E_Commer.dto.response.CartResponse;

import java.util.List;

public interface CartService {

    CartResponse create(CartRequest request);

    CartResponse getById(Long id);

    List<CartResponse> getAll();

    List<CartResponse> getByCustomerId(Long customerId);

    CartResponse update(Long id, CartRequest request);

    void delete(Long id);
}