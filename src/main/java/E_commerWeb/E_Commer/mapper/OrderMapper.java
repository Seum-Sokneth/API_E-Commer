package E_commerWeb.E_Commer.mapper;


import E_commerWeb.E_Commer.dto.response.OrderResponse;
import E_commerWeb.E_Commer.model.Order;
import org.springframework.stereotype.Component;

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

                .build();
    }
}
