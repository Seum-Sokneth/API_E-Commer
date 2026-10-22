package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.PaymentRequest;
import E_commerWeb.E_Commer.dto.response.PaymentResponse;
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
                .orElseThrow(() ->
                        new RuntimeException("Customer not found with id: "
                                + request.getCustomerId())
                );

        // Check order
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() ->
                        new RuntimeException("Order not found with id: "
                                + request.getOrderId())
                );

        // Check duplicate payment
        if (paymentRepository.existsByOrderOrderId(request.getOrderId())) {
            throw new RuntimeException(
                    "Payment already exists for order id: "
                            + request.getOrderId()
            );
        }

        Payment payment = Payment.builder()
                .customer(customer)
                .order(order)
                .paymentType(request.getPaymentType())
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        return paymentMapper.mapToResponse(savedPayment);
    }


    @Override
    @Transactional(readOnly = true)
    public PaymentResponse getById(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Payment not found with id: " + id
                        )
                );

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
                .orElseThrow(() ->
                        new RuntimeException(
                                "Payment not found with id: " + id
                        )
                );

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer not found with id: "
                                        + request.getCustomerId()
                        )
                );

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found with id: "
                                        + request.getOrderId()
                        )
                );

        // If changing the order, make sure the new order
        // doesn't already have another payment.
        if (!payment.getOrder().getOrderId().equals(request.getOrderId())
                && paymentRepository.existsByOrderOrderId(request.getOrderId())) {

            throw new RuntimeException(
                    "Payment already exists for order id: "
                            + request.getOrderId()
            );
        }

        payment.setCustomer(customer);
        payment.setOrder(order);
        payment.setPaymentType(request.getPaymentType());

        Payment updatedPayment = paymentRepository.save(payment);

        return paymentMapper.mapToResponse(updatedPayment);
    }


    @Override
    public void delete(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Payment not found with id: " + id
                        )
                );

        paymentRepository.delete(payment);
    }
}