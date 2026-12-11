package E_commerWeb.E_Commer.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponse {

    private Long customerId;

    private String customerName;

    private String customerEmail;

    private String customerTelephone;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String postalCode;

    private String state;

    private String country;

    private List<Long> cartIds;

    private List<Long> orderIds;

    private List<Long> paymentIds;

    private List<Long> deliveryIds;
}