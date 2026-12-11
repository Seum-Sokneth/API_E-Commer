package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.PaymentRequest;
import E_commerWeb.E_Commer.dto.response.PaymentResponse;
import E_commerWeb.E_Commer.enums.OrderStatus;
import E_commerWeb.E_Commer.enums.PaymentStatus;
import E_commerWeb.E_Commer.exception.BadRequestException;
import E_commerWeb.E_Commer.exception.DuplicateResourceException;
import E_commerWeb.E_Commer.exception.ResourceNotFoundException;
import E_commerWeb.E_Commer.mapper.PaymentMapper;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.Order;
import E_commerWeb.E_Commer.model.Payment;
import E_commerWeb.E_Commer.repository.CustomerRepository;
import E_commerWeb.E_Commer.repository.OrderRepository;
import E_commerWeb.E_Commer.repository.PaymentRepository;
import E_commerWeb.E_Commer.service.sevice.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImp implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final PaymentMapper paymentMapper;


    @Override
    public PaymentResponse create(PaymentRequest request) {

        // Check customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + request.getCustomerId()));

        // Check order
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + request.getOrderId()));

        if (!order.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            throw new BadRequestException("Order does not belong to this customer");
        }
        if (order.getStatus() != OrderStatus.CONFIRMED) {
            throw new BadRequestException("Order must be confirmed before payment can be started");
        }

        // Check duplicate payment
        if (paymentRepository.existsByOrderOrderId(request.getOrderId())) {
            throw new DuplicateResourceException(
                    "Payment already exists for order id: " + request.getOrderId());
        }

        Payment payment = Payment.builder()
                .customer(customer)
                .order(order)
                .paymentType(request.getPaymentType())
                .status(PaymentStatus.PENDING)
                .build();

        Payment savedPayment = paymentRepository.save(payment);
        order.setPayment(savedPayment);
        order.setStatus(OrderStatus.AWAITING_PAYMENT);
        orderRepository.save(order);

        return paymentMapper.mapToResponse(savedPayment);
    }


    @Override
    @Transactional(readOnly = true)
    public PaymentResponse getById(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));

        return paymentMapper.mapToResponse(payment);
    }


    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponse> getAll() {

        return paymentRepository.findAll()
                .stream()
                .map(paymentMapper::mapToResponse)
                .toList();
    }


    @Override
    public PaymentResponse update(Long id, PaymentRequest request) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        if (payment.getStatus() != PaymentStatus.PENDING
                || !payment.getCustomer().getCustomerId().equals(request.getCustomerId())
                || !payment.getOrder().getOrderId().equals(request.getOrderId())) {
            throw new BadRequestException("Only the payment method of a pending payment can be updated");
        }
        payment.setPaymentType(request.getPaymentType());

        Payment updatedPayment = paymentRepository.save(payment);

        return paymentMapper.mapToResponse(updatedPayment);
    }


    @Override
    public void delete(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        if (payment.getStatus() != PaymentStatus.PENDING) {
            throw new BadRequestException("Only a pending payment can be deleted");
        }

        Order order = payment.getOrder();
        paymentRepository.delete(payment);
        order.setPayment(null);
        order.setStatus(OrderStatus.CONFIRMED);
    }
}