package E_commerWeb.E_Commer.dto.response;


import lombok.*;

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
}