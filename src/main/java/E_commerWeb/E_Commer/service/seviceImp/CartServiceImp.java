package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.CartRequest;
import E_commerWeb.E_Commer.dto.response.CartResponse;
import E_commerWeb.E_Commer.model.Cart;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.repository.CartRepository;
import E_commerWeb.E_Commer.repository.CustomerRepository;
import E_commerWeb.E_Commer.repository.ProductRepository;
import E_commerWeb.E_Commer.service.sevice.CartService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional
public class CartServiceImp implements CartService {

    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;


    @Override
    public CartResponse create(CartRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Customer not found: " + request.getCustomerId()
                        )
                );

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Product not found: " + request.getProductId()
                        )
                );

        Cart cart = Cart.builder()
                .customer(customer)
                .product(product)
                .quantity(request.getQuantity())
                .cartValue(request.getCartValue())
                .build();

        Cart savedCart = cartRepository.save(cart);

        return mapToResponse(savedCart);
    }


    @Override
    @Transactional(readOnly = true)
    public CartResponse getById(Long id) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Cart not found: " + id
                        )
                );

        return mapToResponse(cart);
    }


    @Override
    @Transactional(readOnly = true)
    public List<CartResponse> getAll() {

        return cartRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public CartResponse update(Long id, CartRequest request) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Cart not found: " + id
                        )
                );

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Customer not found: " + request.getCustomerId()
                        )
                );

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Product not found: " + request.getProductId()
                        )
                );

        cart.setCustomer(customer);
        cart.setProduct(product);
        cart.setQuantity(request.getQuantity());
        cart.setCartValue(request.getCartValue());

        Cart updatedCart = cartRepository.save(cart);

        return mapToResponse(updatedCart);
    }


    @Override
    public void delete(Long id) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Cart not found: " + id
                        )
                );

        cartRepository.delete(cart);
    }


    private CartResponse mapToResponse(Cart cart) {

        return CartResponse.builder()
                .cartId(cart.getCartId())

                .customerId(
                        cart.getCustomer() != null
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