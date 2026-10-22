package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.ProductCategoryRequest;
import E_commerWeb.E_Commer.dto.response.ProductCategoryResponse;

import java.util.List;

public interface CategoryService {
    ProductCategoryResponse create (ProductCategoryRequest productCategoryRequest);
    ProductCategoryResponse update (ProductCategoryRequest productCategoryRequest , Long id);
    List<ProductCategoryResponse> getAll();
    ProductCategoryResponse getId(Long id);
    void  delete (Long id);
}
