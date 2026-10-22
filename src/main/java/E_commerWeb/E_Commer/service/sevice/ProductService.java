package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.ProductRequest;
import E_commerWeb.E_Commer.dto.response.ProductResponse;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductService {
    ProductResponse create(ProductRequest productRequest);
    ProductResponse update(ProductRequest productRequest , Long id);
    List<ProductResponse>  getAll();
    ProductResponse getId(Long id);
    void  delete (Long id);

}
