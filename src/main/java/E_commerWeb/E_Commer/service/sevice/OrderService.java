package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.OrderRequest;
import E_commerWeb.E_Commer.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse create(OrderRequest request);

    OrderResponse getById(Long id);

    List<OrderResponse> getAll();

    OrderResponse update(Long id, OrderRequest request);

    void delete(Long id);
}
