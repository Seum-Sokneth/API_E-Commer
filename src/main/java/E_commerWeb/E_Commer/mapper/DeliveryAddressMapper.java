package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.request.DeliveryAddressRequest;
import E_commerWeb.E_Commer.dto.response.DeliveryAddressResponse;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.DeliveryAddress;
import org.springframework.stereotype.Component;

@Component
public class DeliveryAddressMapper {

    public DeliveryAddress toEntity(DeliveryAddressRequest request, Customer customer) {
        if (request == null) {
            return null;
        }

        return DeliveryAddress.builder()
                .customer(customer)
                .recipientName(request.getRecipientName())
                .phoneNumber(request.getPhoneNumber())
                .streetAddress(request.getStreetAddress())
                .city(request.getCity())
                .postalCode(request.getPostalCode())
                .build();
    }

    public DeliveryAddressResponse toResponse(DeliveryAddress entity) {
        if (entity == null) {
            return null;
        }

        return DeliveryAddressResponse.builder()
                .addressId(entity.getAddressId())
                .customerId(entity.getCustomer() != null ? entity.getCustomer().getCustomerId() : null)
                .recipientName(entity.getRecipientName())
                .phoneNumber(entity.getPhoneNumber())
                .streetAddress(entity.getStreetAddress())
                .city(entity.getCity())
                .postalCode(entity.getPostalCode())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntityFromRequest(DeliveryAddress entity, DeliveryAddressRequest request, Customer customer) {
        if (request == null || entity == null) {
            return;
        }

        entity.setCustomer(customer);
        entity.setRecipientName(request.getRecipientName());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setStreetAddress(request.getStreetAddress());
        entity.setCity(request.getCity());
        entity.setPostalCode(request.getPostalCode());
    }
}