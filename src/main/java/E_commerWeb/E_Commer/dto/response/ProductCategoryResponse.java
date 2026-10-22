package E_commerWeb.E_Commer.dto.response;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import E_commerWeb.E_Commer.enums.CategoryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryResponse extends BaseEntity {

    private Long categoryId;
    private String categoryName;

    private String categoryTitle;

    private CategoryStatus status;

    private double stock;
    private String categoryType;


}