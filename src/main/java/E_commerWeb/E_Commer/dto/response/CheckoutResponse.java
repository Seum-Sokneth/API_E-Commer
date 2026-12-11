package E_commerWeb.E_Commer.dto.response;

import E_commerWeb.E_Commer.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckoutResponse {

    private Long orderId;
    private Long customerId;
    private String customerName;
    private Long deliveryId;
    private DeliveryAddressResponse deliveryAddress;
    private List<OrderItemResponse> items;
    private BigDecimal totalAmount;
    private OrderStatus status;
}
