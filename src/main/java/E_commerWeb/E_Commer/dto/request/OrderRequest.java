package E_commerWeb.E_Commer.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    @NotNull(message = "Category ID is required")
    private Long categoryId;

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Cart ID is required")
    private Long cartId;

    @NotNull(message = "Customer ID is required")
    private Long customerId;
}
