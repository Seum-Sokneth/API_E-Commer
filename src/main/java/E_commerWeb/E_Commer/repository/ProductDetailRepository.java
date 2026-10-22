package E_commerWeb.E_Commer.repository;

import E_commerWeb.E_Commer.dto.response.ProductResponse;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ProductDetailRepository extends JpaRepository<ProductDetail,Long> {
    List<Product> findAllByDeletedAtIsNull();
}
