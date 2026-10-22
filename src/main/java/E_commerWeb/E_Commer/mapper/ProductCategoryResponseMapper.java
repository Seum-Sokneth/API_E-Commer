
package E_commerWeb.E_Commer.mapper;

import E_commerWeb.E_Commer.dto.response.ProductCategoryResponse;
import E_commerWeb.E_Commer.model.ProductCategory;
import org.springframework.stereotype.Component;

@Component
public class ProductCategoryResponseMapper {

    public ProductCategoryResponse toResponse(ProductCategory category) {

        ProductCategoryResponse response =
                new ProductCategoryResponse();

        response.setCategoryId(category.getCategoryId());
        response.setCategoryName(category.getCategoryName());
        response.setCategoryTitle(category.getCategoryTitle());
        response.setStatus(category.getStatus());
        response.setStock(category.getStock());
        response.setCategoryType(category.getCategoryType());
        response.setCreatedAt(category.getCreatedAt());
        response.setUpdatedAt(category.getUpdatedAt());

        return response;
    }
}

