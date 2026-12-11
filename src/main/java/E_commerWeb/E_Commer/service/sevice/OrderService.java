package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.OrderRequest;
import E_commerWeb.E_Commer.dto.request.CheckoutRequest;
import E_commerWeb.E_Commer.dto.response.OrderResponse;
import E_commerWeb.E_Commer.enums.OrderStatus;

import java.util.List;

public interface OrderService {

    OrderResponse checkout(CheckoutRequest request);

    OrderResponse selectDeliveryAddress(Long orderId, Long addressId);

    OrderResponse confirm(Long orderId);

    OrderResponse updateStatus(Long orderId, OrderStatus status);

    OrderResponse getTracking(Long orderId);

    OrderResponse create(OrderRequest request);

    OrderResponse getById(Long id);

    List<OrderResponse> getAll();

    OrderResponse update(Long id, OrderRequest request);

    void delete(Long id);
}
