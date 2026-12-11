package E_commerWeb.E_Commer.repository;

import E_commerWeb.E_Commer.enums.OrderStatus;
import E_commerWeb.E_Commer.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.Optional;

@NoRepositoryBean
public interface CheckoutRepository extends JpaRepository<Order, Long> {

    Optional<Order> findFirstByCustomer_CustomerIdAndStatusOrderByCreatedAtDesc(
            Long customerId,
            OrderStatus status
    );
}
