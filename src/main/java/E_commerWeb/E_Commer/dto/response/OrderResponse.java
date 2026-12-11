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
public class OrderResponse {

    private Long orderId;

    private Long categoryId;
    private String categoryName;

    private Long productId;
    private String productName;

    private Long cartId;

    private Long customerId;
    private String customerName;

    private Long paymentId;
    private Long deliveryId;
    private DeliveryAddressResponse deliveryAddress;

    private List<OrderItemResponse> items;

    private BigDecimal totalAmount;

    private OrderStatus status;
}