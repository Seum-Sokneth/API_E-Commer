package E_commerWeb.E_Commer.dto.response;


import E_commerWeb.E_Commer.enums.PaymentType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {

    private Long paymentId;

    private Long customerId;
    private String customerName;

    private Long orderId;

    private PaymentType paymentType;
}
