package E_commerWeb.E_Commer.mapper;


import E_commerWeb.E_Commer.dto.response.CartResponse;
import E_commerWeb.E_Commer.model.Cart;

public class CartMapper {

    public static CartResponse mapToResponse(Cart cart) {

        return CartResponse.builder()
                .cartId(cart.getCartId())

                .customerId(cart.getCustomer() != null
                                ? cart.getCustomer().getCustomerId()
                                : null
                )



                .productId(
                        cart.getProduct() != null
                                ? cart.getProduct().getProductId()
                                : null
                )

                .productName(
                        cart.getProduct() != null
                                ? cart.getProduct().getProductName()
                                : null
                )

                .quantity(cart.getQuantity())
                .cartValue(cart.getCartValue())

                .build();
    }
}