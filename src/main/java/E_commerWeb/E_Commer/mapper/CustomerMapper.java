package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.request.CustomerRequest;
import E_commerWeb.E_Commer.dto.response.CustomerResponse;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.DeliveryAddress;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest request) {
        return Customer.builder()
                .customerTelephone(request.getCustomerTelephone())
                .addressLine1(request.getAddressLine1())
                .addressLine2(request.getAddressLine2())
                .city(request.getCity())
                .postalCode(request.getPostalCode())
                .state(request.getState())
                .country(request.getCountry())
                .build();
    }

    public CustomerResponse toResponse(Customer customer) {
        String customerName = null;
        String customerEmail = null;
        if (customer.getUser() != null) {
            customerName = customer.getUser().getName();
            customerEmail = customer.getUser().getEmail();
        }

        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())

                // User information
                .customerName(customerName)
                .customerEmail(customerEmail)

                // Customer information
                .customerTelephone(customer.getCustomerTelephone())
                .addressLine1(customer.getAddressLine1())
                .addressLine2(customer.getAddressLine2())
                .city(customer.getCity())
                .postalCode(customer.getPostalCode())
                .state(customer.getState())
                .country(customer.getCountry())

                .cartIds(
                        customer.getCarts() != null
                                ? customer.getCarts()
                                .stream()
                                .map(cart -> cart.getCartId())
                                .toList()
                                : Collections.emptyList()
                )

                .orderIds(
                        customer.getOrders() != null
                                ? customer.getOrders()
                                .stream()
                                .map(order -> order.getOrderId())
                                .toList()
                                : Collections.emptyList()
                )

                .paymentIds(
                        customer.getPayments() != null
                                ? customer.getPayments()
                                .stream()
                                .map(payment -> payment.getPaymentId())
                                .toList()
                                : Collections.emptyList()
                )

                .deliveryIds(
                        customer.getDeliveries() != null
                                ? customer.getDeliveries()
                                .stream()
                                .map(DeliveryAddress::getAddressId)
                                .toList()
                                : Collections.emptyList()
                )

                .build();
    }

    public void updateEntity(Customer customer, CustomerRequest request) {

        customer.setCustomerTelephone(request.getCustomerTelephone());
        customer.setAddressLine1(request.getAddressLine1());
        customer.setAddressLine2(request.getAddressLine2());
        customer.setCity(request.getCity());
        customer.setPostalCode(request.getPostalCode());
        customer.setState(request.getState());
        customer.setCountry(request.getCountry()
        );
    }
}