package E_commerWeb.E_Commer.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckoutRequest {

    @NotNull
    private Long cartId;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long productId;

    @Size(max = 30)
    private String customerTelephone;

    @NotBlank
    private String addressLine1;

    private String addressLine2;

    @NotBlank
    private String city;

    private String postalCode;

    private String state;

    @NotBlank
    private String country;
}