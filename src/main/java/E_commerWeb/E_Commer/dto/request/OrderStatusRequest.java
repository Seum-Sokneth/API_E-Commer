package E_commerWeb.E_Commer.dto.request;

import E_commerWeb.E_Commer.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrderStatusRequest {

    @NotNull(message = "Order status is required")
    private OrderStatus status;
}
