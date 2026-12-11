package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.CartRequest;
import E_commerWeb.E_Commer.dto.response.CartResponse;
import E_commerWeb.E_Commer.exception.BadRequestException;
import E_commerWeb.E_Commer.exception.ResourceNotFoundException;
import E_commerWeb.E_Commer.model.Cart;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.repository.CartRepository;
import E_commerWeb.E_Commer.repository.CustomerRepository;
import E_commerWeb.E_Commer.repository.ProductRepository;
import E_commerWeb.E_Commer.service.sevice.CartService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found: " + request.getCustomerId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + request.getProductId()));

        Cart cart = cartRepository.findByCustomer_CustomerIdAndProduct_ProductId(
                        customer.getCustomerId(), product.getProductId())
                .orElseGet(() -> Cart.builder()
                        .customer(customer)
                        .product(product)
                        .quantity(0)
                        .build());

        int quantity = cart.getQuantity() + request.getQuantity();
        validateStock(product, quantity);
        cart.setQuantity(quantity);
        cart.setCartValue(unitPrice(product).multiply(BigDecimal.valueOf(quantity)));
        if (!customer.getCarts().contains(cart)) {
            customer.getCarts().add(cart);
        }
        Cart savedCart = cartRepository.save(cart);

        return mapToResponse(savedCart);
    }


    @Override
    @Transactional(readOnly = true)
    public CartResponse getById(Long id) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found: " + id));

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
    @Transactional(readOnly = true)
    public List<CartResponse> getByCustomerId(Long customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found: " + customerId);
        }
        return cartRepository.findByCustomer_CustomerId(customerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    public CartResponse update(Long id, CartRequest request) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found: " + id));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found: " + request.getCustomerId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + request.getProductId()));

        if (!cart.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            cart.getCustomer().getCarts().remove(cart);
            customer.getCarts().add(cart);
            cart.setCustomer(customer);
        }
        validateStock(product, request.getQuantity());
        cart.setProduct(product);
        cart.setQuantity(request.getQuantity());
        cart.setCartValue(unitPrice(product).multiply(BigDecimal.valueOf(request.getQuantity())));

        Cart updatedCart = cartRepository.save(cart);

        return mapToResponse(updatedCart);
    }


    @Override
    public void delete(Long id) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found: " + id));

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

                .customerName(
                        cart.getCustomer() != null && cart.getCustomer().getUser() != null
                                ? cart.getCustomer().getUser().getName()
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

    private BigDecimal unitPrice(Product product) {
        if (product.getProductPrice() == null || product.getProductPrice() < 0) {
            throw new BadRequestException("Product has an invalid price: " + product.getProductId());
        }
        return BigDecimal.valueOf(product.getProductPrice()).setScale(2, RoundingMode.HALF_UP);
    }

    private void validateStock(Product product, int quantity) {
        if (product.getStock() != null && quantity > product.getStock()) {
            throw new BadRequestException("Insufficient stock for product: " + product.getProductId());
        }
    }
}