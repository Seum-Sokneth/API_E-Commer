package E_commerWeb.E_Commer.repository;

import E_commerWeb.E_Commer.model.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository  extends JpaRepository<ProductCategory , Long> {
    List<ProductCategory> findAllByDeletedAtIsNull();
}
