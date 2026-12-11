package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.CheckoutRequest;
import E_commerWeb.E_Commer.enums.OrderStatus;
import E_commerWeb.E_Commer.exception.BadRequestException;
import E_commerWeb.E_Commer.mapper.OrderMapper;
import E_commerWeb.E_Commer.model.*;
import E_commerWeb.E_Commer.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OrderServiceImpTest {

    private OrderRepository orderRepository;
    private ProductRepository productRepository;
    private CartRepository cartRepository;
    private CustomerRepository customerRepository;
    private DeliveryAddressRepository deliveryAddressRepository;
    private OrderServiceImp orderService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        CategoryRepository categoryRepository = mock(CategoryRepository.class);
        productRepository = mock(ProductRepository.class);
        cartRepository = mock(CartRepository.class);
        customerRepository = mock(CustomerRepository.class);
        deliveryAddressRepository = mock(DeliveryAddressRepository.class);
        orderService = new OrderServiceImp(
                orderRepository,
                categoryRepository,
                productRepository,
                cartRepository,
                customerRepository,
                deliveryAddressRepository,
                new OrderMapper()
        );
    }

    @Test
    void checkoutCombinesAllCustomerCartItemsAndCalculatesTotalFromProductPrices() {
        Customer customer = customer(10L);
        DeliveryAddress address = DeliveryAddress.builder()
                .addressId(30L)
                .customer(customer)
                .recipientName("Customer")
                .phoneNumber("123456789")
                .streetAddress("1 Main Street")
                .city("City")
                .postalCode("12345")
                .build();
        Product firstProduct = product(1L, "First", 12.50, 5);
        Product secondProduct = product(2L, "Second", 3.25, 4);
        Cart firstCart = cart(20L, customer, firstProduct, 2);
        Cart secondCart = cart(21L, customer, secondProduct, 3);

        when(customerRepository.findById(10L)).thenReturn(Optional.of(customer));
        when(deliveryAddressRepository.findById(30L)).thenReturn(Optional.of(address));
        when(orderRepository.findFirstByCustomer_CustomerIdAndStatusOrderByCreatedAtDesc(
                10L, OrderStatus.CHECKOUT)).thenReturn(Optional.empty());
        when(cartRepository.findByCustomer_CustomerId(10L))
                .thenReturn(List.of(firstCart, secondCart));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var response = orderService.checkout(new CheckoutRequest(10L, 30L));

        assertEquals(OrderStatus.CHECKOUT, response.getStatus());
        assertEquals(30L, response.getDeliveryId());
        assertNotNull(address.getOrder());
        assertEquals(OrderStatus.CHECKOUT, address.getOrder().getStatus());
        assertEquals(2, response.getItems().size());
        assertEquals(0, new BigDecimal("34.75").compareTo(response.getTotalAmount()));
        assertEquals(5, response.getItems().stream().mapToInt(item -> item.getQuantity()).sum());
        verify(deliveryAddressRepository).save(address);
    }

    @Test
    void confirmationRequiresAddressThenDecrementsStockAndClearsUnchangedCartItems() {
        Customer customer = customer(10L);
        Product product = product(1L, "Product", 10.00, 5);
        Cart cart = cart(20L, customer, product, 2);
        DeliveryAddress address = DeliveryAddress.builder()
                .addressId(30L)
                .customer(customer)
                .build();
        OrderItem item = OrderItem.builder()
                .orderItemId(40L)
                .product(product)
                .quantity(2)
                .unitPrice(new BigDecimal("10.00"))
                .lineTotal(new BigDecimal("20.00"))
                .sourceCartId(20L)
                .build();
        Order order = Order.builder()
                .orderId(50L)
                .customer(customer)
                .items(new java.util.ArrayList<>(List.of(item)))
                .totalAmount(new BigDecimal("20.00"))
                .status(OrderStatus.CHECKOUT)
                .build();
        item.setOrder(order);

        when(orderRepository.findById(50L)).thenReturn(Optional.of(order));
        when(deliveryAddressRepository.findById(30L)).thenReturn(Optional.of(address));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertThrows(BadRequestException.class, () -> orderService.confirm(50L));

        orderService.selectDeliveryAddress(50L, 30L);
        when(cartRepository.findById(20L)).thenReturn(Optional.of(cart));

        var response = orderService.confirm(50L);

        assertEquals(OrderStatus.CONFIRMED, response.getStatus());
        assertEquals(3, product.getStock());
        verify(cartRepository).delete(cart);
        verify(productRepository).save(product);
    }

    private Customer customer(Long id) {
        Customer customer = new Customer();
        customer.setCustomerId(id);
        return customer;
    }

    private Product product(Long id, String name, double price, int stock) {
        Product product = new Product();
        product.setProductId(id);
        product.setProductName(name);
        product.setProductPrice(price);
        product.setStock(stock);
        return product;
    }

    private Cart cart(Long id, Customer customer, Product product, int quantity) {
        return Cart.builder()
                .cartId(id)
                .customer(customer)
                .product(product)
                .quantity(quantity)
                .cartValue(BigDecimal.ZERO)
                .build();
    }
}
