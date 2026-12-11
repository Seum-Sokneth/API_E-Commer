package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.response.PaymentResponse;
import E_commerWeb.E_Commer.model.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    public PaymentResponse mapToResponse(Payment payment) {

        return PaymentResponse.builder()
                .paymentId(payment.getPaymentId())

                .customerId(
                        payment.getCustomer() != null
                                ? payment.getCustomer().getCustomerId()
                                : null
                )

                .customerName(
                        payment.getCustomer() != null && payment.getCustomer().getUser() != null
                                ? payment.getCustomer().getUser().getName()
                                : null
                )

                .orderId(
                        payment.getOrder() != null
                                ? payment.getOrder().getOrderId()
                                : null
                )

                .paymentType(payment.getPaymentType())
                .status(payment.getStatus())

                .build();
    }
}