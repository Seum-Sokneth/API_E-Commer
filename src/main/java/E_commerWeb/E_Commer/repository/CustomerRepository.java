package E_commerWeb.E_Commer.repository;

import E_commerWeb.E_Commer.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByUser_Id(Long userId);

    boolean existsByUserEmail(String email);

    Optional<Customer> findByUserEmail(String email);
    @Query("SELECT c FROM Customer c JOIN FETCH c.user")
    List<Customer> findAllWithUser();
}