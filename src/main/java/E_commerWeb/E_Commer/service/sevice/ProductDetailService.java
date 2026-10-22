package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.ProductDetailRequest;
import E_commerWeb.E_Commer.dto.response.ProductDetailResponse;

import java.util.List;

public interface ProductDetailService {

    ProductDetailResponse create(Long productId, ProductDetailRequest request);

    ProductDetailResponse update(Long id, ProductDetailRequest request);

    ProductDetailResponse getById(Long id);

    List<ProductDetailResponse> getAll();

    void delete(Long id);
}