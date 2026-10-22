package E_commerWeb.E_Commer.repository;

import E_commerWeb.E_Commer.model.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product , Long> {
    List<Product> findAllByDeletedAtIsNull();
    boolean existsByProductSku(@NotBlank(message = "Product SKU is required") @Size(max = 100, message = "Product SKU must not exceed 100 characters") String productSku);
}
