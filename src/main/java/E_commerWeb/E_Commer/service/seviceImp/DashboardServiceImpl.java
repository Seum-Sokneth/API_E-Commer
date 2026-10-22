package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.response.DashboardResponse;
import E_commerWeb.E_Commer.service.sevice.DashboardService;

import E_commerWeb.E_Commer.dto.response.DashboardResponse;
import E_commerWeb.E_Commer.repository.CustomerRepository;
import E_commerWeb.E_Commer.repository.OrderRepository;
import E_commerWeb.E_Commer.repository.PaymentRepository;
import E_commerWeb.E_Commer.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public DashboardResponse getDashboardSummary() {

        Long totalProducts = productRepository.count();

        Long totalCustomers = customerRepository.count();

        Long totalOrders = orderRepository.count();

        Long totalPayments = paymentRepository.count();

        return DashboardResponse.builder()
                .totalProducts(totalProducts)
                .totalCustomers(totalCustomers)
                .totalOrders(totalOrders)
                .totalPayments(totalPayments)
                .totalRevenue(BigDecimal.ZERO)
                .build();
    }
}
