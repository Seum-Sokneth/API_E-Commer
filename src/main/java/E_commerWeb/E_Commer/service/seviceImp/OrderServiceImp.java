package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.OrderRequest;
import E_commerWeb.E_Commer.dto.response.OrderResponse;
import E_commerWeb.E_Commer.mapper.OrderMapper;
import E_commerWeb.E_Commer.model.Cart;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.Order;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductCategory;
import E_commerWeb.E_Commer.repository.*;
import E_commerWeb.E_Commer.service.sevice.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final CategoryRepository productCategoryRepository;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;
    private final OrderMapper orderMapper;


    // =========================
    // CREATE
    // =========================
    @Override
    public OrderResponse create(OrderRequest request) {

        ProductCategory category =
                productCategoryRepository.findById(request.getCategoryId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Category not found with id: "
                                                + request.getCategoryId()
                                )
                        );

        Product product =
                productRepository.findById(request.getProductId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Product not found with id: "
                                                + request.getProductId()
                                )
                        );

        Cart cart =
                cartRepository.findById(request.getCartId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Cart not found with id: "
                                                + request.getCartId()
                                )
                        );

        Customer customer =
                customerRepository.findById(request.getCustomerId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer not found with id: "
                                                + request.getCustomerId()
                                )
                        );

        Order order = Order.builder()
                .category(category)
                .product(product)
                .cart(cart)
                .customer(customer)
                .build();

        Order savedOrder = orderRepository.save(order);

        return orderMapper.mapToResponse(savedOrder);
    }


    // =========================
    // GET BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with id: " + id
                        )
                );

        return orderMapper.mapToResponse(order);
    }


    // =========================
    // GET ALL
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getAll() {

        return orderRepository.findAll()
                .stream()
                .map(orderMapper::mapToResponse)
                .toList();
    }


    // =========================
    // UPDATE
    // =========================
    @Override
    public OrderResponse update(Long id, OrderRequest request) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with id: " + id
                        )
                );

        ProductCategory category =
                productCategoryRepository.findById(request.getCategoryId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Category not found with id: "
                                                + request.getCategoryId()
                                )
                        );

        Product product =
                productRepository.findById(request.getProductId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Product not found with id: "
                                                + request.getProductId()
                                )
                        );

        Cart cart =
                cartRepository.findById(request.getCartId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Cart not found with id: "
                                                + request.getCartId()
                                )
                        );

        Customer customer =
                customerRepository.findById(request.getCustomerId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer not found with id: "
                                                + request.getCustomerId()
                                )
                        );

        order.setCategory(category);
        order.setProduct(product);
        order.setCart(cart);
        order.setCustomer(customer);

        Order updatedOrder = orderRepository.save(order);

        return orderMapper.mapToResponse(updatedOrder);
    }


    // =========================
    // DELETE
    // =========================
    @Override
    public void delete(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with id: " + id
                        )
                );

        orderRepository.delete(order);
    }
}