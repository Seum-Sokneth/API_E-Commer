package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.CheckoutRequest;
import E_commerWeb.E_Commer.dto.request.OrderRequest;
import E_commerWeb.E_Commer.dto.response.OrderResponse;
import E_commerWeb.E_Commer.enums.OrderStatus;
import E_commerWeb.E_Commer.enums.PaymentStatus;
import E_commerWeb.E_Commer.exception.BadRequestException;
import E_commerWeb.E_Commer.exception.DuplicateResourceException;
import E_commerWeb.E_Commer.exception.ResourceNotFoundException;
import E_commerWeb.E_Commer.mapper.OrderMapper;
import E_commerWeb.E_Commer.model.*;
import E_commerWeb.E_Commer.repository.*;
import E_commerWeb.E_Commer.service.sevice.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
    private final DeliveryAddressRepository deliveryAddressRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponse checkout(CheckoutRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + request.getCustomerId()));
        DeliveryAddress deliveryAddress = deliveryAddressRepository.findById(request.getDeliveryAddressId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Delivery address not found with id: " + request.getDeliveryAddressId()));
        if (deliveryAddress.getCustomer() == null
                || !deliveryAddress.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            throw new BadRequestException("Delivery address does not belong to this customer");
        }

        if (orderRepository.findFirstByCustomer_CustomerIdAndStatusOrderByCreatedAtDesc(
                customer.getCustomerId(), OrderStatus.CHECKOUT).isPresent()) {
            throw new DuplicateResourceException("Customer already has an unfinished checkout");
        }

        List<Cart> carts = cartRepository.findByCustomer_CustomerId(customer.getCustomerId());
        if (carts.isEmpty()) {
            throw new BadRequestException("Cannot checkout with an empty cart");
        }

        Order order = Order.builder()
                .customer(customer)
                .deliveryAddress(deliveryAddress)
                .status(OrderStatus.CHECKOUT)
                .totalAmount(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP))
                .build();
        for (Cart cart : carts) {
            addCartItem(order, cart);
        }
        order.setTotalAmount(order.getItems().stream()
                .map(OrderItem::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP));

        Order savedOrder = orderRepository.save(order);
        deliveryAddress.setOrder(savedOrder);
        deliveryAddressRepository.save(deliveryAddress);
        return orderMapper.mapToResponse(savedOrder);
    }

    @Override
    public OrderResponse selectDeliveryAddress(Long orderId, Long addressId) {
        Order order = findOrder(orderId);
        requireStatus(order, OrderStatus.CHECKOUT);

        DeliveryAddress address = deliveryAddressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Delivery address not found with id: " + addressId));
        if (!address.getCustomer().getCustomerId().equals(order.getCustomer().getCustomerId())) {
            throw new BadRequestException("Delivery address does not belong to this order's customer");
        }

        order.setDeliveryAddress(address);
        Order savedOrder = orderRepository.save(order);
        address.setOrder(savedOrder);
        deliveryAddressRepository.save(address);
        return orderMapper.mapToResponse(savedOrder);
    }

    @Override
    public OrderResponse confirm(Long orderId) {
        Order order = findOrder(orderId);
        requireStatus(order, OrderStatus.CHECKOUT);
        if (order.getDeliveryAddress() == null) {
            throw new BadRequestException("Select a delivery address before confirming the order");
        }
        if (order.getItems().isEmpty()) {
            throw new BadRequestException("Cannot confirm an order without items");
        }

        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            if (product.getStock() != null) {
                if (product.getStock() < item.getQuantity()) {
                    throw new BadRequestException("Insufficient stock for product: " + product.getProductId());
                }
                product.setStock(product.getStock() - item.getQuantity());
                productRepository.save(product);
            }
        }

        List<Long> checkedOutCartIds = order.getItems().stream()
                .map(OrderItem::getSourceCartId)
                .filter(id -> id != null)
                .toList();
        for (Long cartId : checkedOutCartIds) {
            cartRepository.findById(cartId).ifPresent(cart -> {
                boolean unchanged = order.getItems().stream().anyMatch(item ->
                        cartId.equals(item.getSourceCartId())
                                && cart.getProduct().getProductId().equals(item.getProduct().getProductId())
                                && cart.getQuantity().equals(item.getQuantity()));
                if (unchanged) {
                    if (order.getCart() != null && cartId.equals(order.getCart().getCartId())) {
                        order.setCart(null);
                        orderRepository.saveAndFlush(order);
                    }
                    cartRepository.delete(cart);
                }
            });
        }

        order.setStatus(OrderStatus.CONFIRMED);
        return orderMapper.mapToResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse updateStatus(Long orderId, OrderStatus status) {
        Order order = findOrder(orderId);
        OrderStatus current = statusOf(order);

        boolean validTransition = switch (current) {
            case AWAITING_PAYMENT -> status == OrderStatus.PAID;
            case PAID -> status == OrderStatus.PROCESSING;
            case PROCESSING -> status == OrderStatus.SHIPPED;
            case SHIPPED -> status == OrderStatus.DELIVERED;
            default -> false;
        };
        if (!validTransition) {
            throw new BadRequestException("Invalid order status transition: " + current + " -> " + status);
        }

        order.setStatus(status);
        if (status == OrderStatus.PAID && order.getPayment() != null) {
            order.getPayment().setStatus(PaymentStatus.PAID);
        }
        return orderMapper.mapToResponse(orderRepository.save(order));
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getTracking(Long orderId) {
        return orderMapper.mapToResponse(findOrder(orderId));
    }

    @Override
    public OrderResponse create(OrderRequest request) {
        ProductCategory category = productCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.getCategoryId()));
        Cart cart = cartRepository.findById(request.getCartId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found with id: " + request.getCartId()));
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + request.getCustomerId()));
        if (!cart.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            throw new BadRequestException("Cart does not belong to this customer");
        }
        if (cart.getProduct().getCategory() == null
                || !cart.getProduct().getCategory().getCategoryId().equals(category.getCategoryId())) {
            throw new BadRequestException("Category does not match the cart product");
        }
        if (orderRepository.findFirstByCustomer_CustomerIdAndStatusOrderByCreatedAtDesc(
                customer.getCustomerId(), OrderStatus.CHECKOUT).isPresent()) {
            throw new DuplicateResourceException("Customer already has an unfinished checkout");
        }

        Order order = Order.builder()
                .customer(customer)
                .category(category)
                .cart(cart)
                .product(cart.getProduct())
                .status(OrderStatus.CHECKOUT)
                .build();
        addCartItem(order, cart);
        order.setTotalAmount(order.getItems().get(0).getLineTotal());
        return orderMapper.mapToResponse(orderRepository.save(order));
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        return orderMapper.mapToResponse(findOrder(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getAll() {
        return orderRepository.findAll().stream()
                .map(orderMapper::mapToResponse)
                .toList();
    }

    @Override
    public OrderResponse update(Long id, OrderRequest request) {
        Order order = findOrder(id);
        requireStatus(order, OrderStatus.CHECKOUT);

        ProductCategory category = productCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.getCategoryId()));
        Cart cart = cartRepository.findById(request.getCartId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found with id: " + request.getCartId()));
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + request.getCustomerId()));
        if (!cart.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            throw new BadRequestException("Cart does not belong to this customer");
        }

        order.setCategory(category);
        order.setProduct(cart.getProduct());
        order.setCart(cart);
        order.setCustomer(customer);
        order.getItems().clear();
        addCartItem(order, cart);
        order.setTotalAmount(order.getItems().get(0).getLineTotal());
        return orderMapper.mapToResponse(orderRepository.save(order));
    }

    @Override
    public void delete(Long id) {
        Order order = findOrder(id);
        if (statusOf(order) != OrderStatus.CHECKOUT && statusOf(order) != OrderStatus.CANCELLED) {
            throw new BadRequestException("Only an unfinished or cancelled order can be deleted");
        }
        orderRepository.delete(order);
    }

    private Order findOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));
    }

    private void requireStatus(Order order, OrderStatus required) {
        if (statusOf(order) != required) {
            throw new BadRequestException("Order must be in " + required + " status");
        }
    }

    private OrderStatus statusOf(Order order) {
        return order.getStatus() == null ? OrderStatus.CHECKOUT : order.getStatus();
    }

    private void addCartItem(Order order, Cart cart) {
        Product product = cart.getProduct();
        if (product == null || product.getProductPrice() == null || product.getProductPrice() < 0) {
            throw new BadRequestException("Cart contains a product with an invalid price");
        }
        BigDecimal unitPrice = BigDecimal.valueOf(product.getProductPrice())
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(cart.getQuantity()))
                .setScale(2, RoundingMode.HALF_UP);
        OrderItem item = OrderItem.builder()
                .order(order)
                .product(product)
                .quantity(cart.getQuantity())
                .unitPrice(unitPrice)
                .lineTotal(lineTotal)
                .sourceCartId(cart.getCartId())
                .build();
        order.getItems().add(item);
    }
}
