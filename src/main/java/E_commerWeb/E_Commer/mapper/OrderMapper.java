package E_commerWeb.E_Commer.mapper;


import E_commerWeb.E_Commer.dto.response.OrderResponse;
import E_commerWeb.E_Commer.dto.response.OrderItemResponse;
import E_commerWeb.E_Commer.dto.response.DeliveryAddressResponse;
import E_commerWeb.E_Commer.enums.OrderStatus;
import E_commerWeb.E_Commer.model.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderResponse mapToResponse(Order order) {

        return OrderResponse.builder()
                .orderId(order.getOrderId())

                // Category
                .categoryId(
                        order.getCategory() != null
                                ? order.getCategory().getCategoryId()
                                : null
                )

                .categoryName(
                        order.getCategory() != null
                                ? order.getCategory().getCategoryName()
                                : null
                )

                // Product
                .productId(
                        order.getProduct() != null
                                ? order.getProduct().getProductId()
                                : null
                )

                .productName(
                        order.getProduct() != null
                                ? order.getProduct().getProductName()
                                : null
                )

                // Cart
                .cartId(
                        order.getCart() != null
                                ? order.getCart().getCartId()
                                : null
                )

                // Customer
                .customerId(
                        order.getCustomer() != null
                                ? order.getCustomer().getCustomerId()
                                : null
                )
                .customerName(
                        order.getCustomer() != null && order.getCustomer().getUser() != null
                                ? order.getCustomer().getUser().getName()
                                : null
                )

//                .customerName(
//                        order.getCustomer() != null
//                                ? order.getCustomer().getCustomerName()
//                                : null
//                )

                // Payment
                .paymentId(
                        order.getPayment() != null
                                ? order.getPayment().getPaymentId()
                                : null
                )

                // Delivery
                .deliveryId(
                        order.getDeliveryAddress() != null
                                ? order.getDeliveryAddress().getAddressId()
                                : null
                )
                .deliveryAddress(order.getDeliveryAddress() == null ? null
                        : DeliveryAddressResponse.builder()
                                .addressId(order.getDeliveryAddress().getAddressId())
                                .customerId(order.getDeliveryAddress().getCustomer().getCustomerId())
                                .recipientName(order.getDeliveryAddress().getRecipientName())
                                .phoneNumber(order.getDeliveryAddress().getPhoneNumber())
                                .streetAddress(order.getDeliveryAddress().getStreetAddress())
                                .city(order.getDeliveryAddress().getCity())
                                .postalCode(order.getDeliveryAddress().getPostalCode())
                                .build())

                .items(order.getItems() == null ? List.of() : order.getItems().stream()
                        .map(item -> OrderItemResponse.builder()
                                .orderItemId(item.getOrderItemId())
                                .productId(item.getProduct().getProductId())
                                .productName(item.getProduct().getProductName())
                                .quantity(item.getQuantity())
                                .unitPrice(item.getUnitPrice())
                                .lineTotal(item.getLineTotal())
                                .build())
                        .toList())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus() != null
                        ? order.getStatus()
                        : OrderStatus.CHECKOUT)
                .build();
    }
}
