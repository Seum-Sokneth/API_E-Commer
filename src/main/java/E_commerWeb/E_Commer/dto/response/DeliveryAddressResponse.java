package E_commerWeb.E_Commer.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryAddressResponse {

    private Long addressId;
    private Long customerId;
    private String recipientName;
    private String phoneNumber;
    private String streetAddress;
    private String city;
    private String postalCode;

    // Auditing fields inherited from BaseEntity
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}