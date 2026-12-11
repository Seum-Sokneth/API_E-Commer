package E_commerWeb.E_Commer.dto.response;


import E_commerWeb.E_Commer.enums.PaymentType;
import E_commerWeb.E_Commer.enums.PaymentStatus;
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

    private PaymentStatus status;
}
