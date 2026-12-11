package E_commerWeb.E_Commer.repository;

import E_commerWeb.E_Commer.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByCustomer_CustomerId(Long customerId);

    Optional<Cart> findByCustomer_CustomerIdAndProduct_ProductId(Long customerId, Long productId);
}