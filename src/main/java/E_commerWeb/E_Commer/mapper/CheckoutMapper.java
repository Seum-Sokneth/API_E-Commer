package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.response.CheckoutResponse;
import E_commerWeb.E_Commer.dto.response.OrderResponse;
import org.springframework.stereotype.Component;

@Component
public class CheckoutMapper {

    public CheckoutResponse mapToResponse(OrderResponse order) {
        return CheckoutResponse.builder()
                .orderId(order.getOrderId())
                .customerId(order.getCustomerId())
                .customerName(order.getCustomerName())
                .deliveryId(order.getDeliveryId())
                .deliveryAddress(order.getDeliveryAddress())
                .items(order.getItems())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .build();
    }
}
