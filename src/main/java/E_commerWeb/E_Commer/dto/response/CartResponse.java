package E_commerWeb.E_Commer.dto.response;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartResponse {

    private Long cartId;

    private Long customerId;
    private String customerName;

    private Long productId;
    private String productName;

    private Integer quantity;

    private BigDecimal cartValue;
}
