package E_commerWeb.E_Commer.dto.request;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;

import E_commerWeb.E_Commer.enums.CategoryStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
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
public class ProductCategoryRequest extends BaseEntity {

    @NotBlank(message = "Category name is required")
    @Size(max = 100, message = "Category name must not exceed 100 characters")
    private String categoryName;

    private String categoryTitle;

    @NotNull(message = "Status is required")
    private CategoryStatus status;

    @PositiveOrZero(message = "Stock cannot be negative")
    private double stock;

    @Size(max = 100, message = "Category type must not exceed 100 characters")
    private String categoryType;

}