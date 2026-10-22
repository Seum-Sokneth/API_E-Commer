
package E_commerWeb.E_Commer.dto.request;

import E_commerWeb.E_Commer.enums.PaymentType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Order ID is required")
    private Long orderId;

    @NotNull(message = "Payment type is required")
    private PaymentType paymentType;
}


