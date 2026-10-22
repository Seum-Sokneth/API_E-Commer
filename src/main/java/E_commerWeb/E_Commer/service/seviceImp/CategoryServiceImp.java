
package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.ProductCategoryRequest;
import E_commerWeb.E_Commer.dto.response.ProductCategoryResponse;
import E_commerWeb.E_Commer.exception.ResourceNotFoundException;
import E_commerWeb.E_Commer.mapper.ProductCategoryResponseMapper;
import E_commerWeb.E_Commer.model.ProductCategory;
import E_commerWeb.E_Commer.repository.CategoryRepository;
import E_commerWeb.E_Commer.service.sevice.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductCategoryResponseMapper responseMapper;

    @Override
    public ProductCategoryResponse create(
            ProductCategoryRequest productCategoryRequest
    ) {

        ProductCategory category = ProductCategory.builder()
                .categoryName(productCategoryRequest.getCategoryName())
                .categoryTitle(productCategoryRequest.getCategoryTitle())
                .status(productCategoryRequest.getStatus())
                .stock(productCategoryRequest.getStock())
                .categoryType(productCategoryRequest.getCategoryType())
                .build();

        ProductCategory savedCategory =
                categoryRepository.save(category);

        return responseMapper.toResponse(savedCategory);
    }


    @Override
    public ProductCategoryResponse update(ProductCategoryRequest request, Long id) {
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id
                        )
                );

        category.setCategoryName(request.getCategoryName());
        category.setCategoryTitle(request.getCategoryTitle());
        category.setStatus(request.getStatus());
        category.setStock(request.getStock());
        category.setCategoryType(request.getCategoryType());

        ProductCategory updatedCategory =
                categoryRepository.save(category);

        return responseMapper.toResponse(updatedCategory);
    }


    @Override
    @Transactional(readOnly = true)
    public List<ProductCategoryResponse> getAll() {

        return categoryRepository.findAllByDeletedAtIsNull()
                .stream()
                .map(responseMapper::toResponse)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public ProductCategoryResponse getId(Long id) {

        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id
                        )
                );
        return responseMapper.toResponse(category);
    }

    @Override
    public void delete(Long id) {
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + id
                        )
                );
        category.setDeletedAt(LocalDateTime.now());
        categoryRepository.save(category);
    }
}

