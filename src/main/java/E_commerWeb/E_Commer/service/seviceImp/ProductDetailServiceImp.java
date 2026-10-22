package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.ProductDetailRequest;
import E_commerWeb.E_Commer.dto.response.ProductDetailResponse;
import E_commerWeb.E_Commer.model.Product;
import E_commerWeb.E_Commer.model.ProductDetail;
import E_commerWeb.E_Commer.repository.ProductDetailRepository;
import E_commerWeb.E_Commer.repository.ProductRepository;

import E_commerWeb.E_Commer.service.sevice.ProductDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductDetailServiceImp implements ProductDetailService {

    private final ProductDetailRepository productDetailRepository;
    private final ProductRepository productRepository;

    @Override
    public ProductDetailResponse create(Long productId, ProductDetailRequest request) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        ProductDetail detail = ProductDetail.builder()
                .brand(request.getBrand())
                .model(request.getModel())
                .color(request.getColor())
                .ram(request.getRam())
                .cpu(request.getCpu())
                .gpu(request.getGpu())
                .specifications(request.getSpecifications())
                .product(product)
                .build();

        ProductDetail saved = productDetailRepository.save(detail);

        return mapToResponse(saved);
    }

    @Override
    public ProductDetailResponse update(Long id, ProductDetailRequest request) {

        ProductDetail detail = productDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Detail not found"));

        detail.setBrand(request.getBrand());
        detail.setModel(request.getModel());
        detail.setColor(request.getColor());
        detail.setRam(request.getRam());
        detail.setCpu(request.getCpu());
        detail.setGpu(request.getGpu());
        detail.setSpecifications(request.getSpecifications());

        ProductDetail updated = productDetailRepository.save(detail);

        return mapToResponse(updated);
    }

    @Override
    public ProductDetailResponse getById(Long id) {

        ProductDetail detail = productDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Detail not found"));

        return mapToResponse(detail);
    }

    @Override
    public List<ProductDetailResponse> getAll() {

        return productDetailRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {

        ProductDetail detail = productDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Detail not found"));
        detail.setUpdatedAt(LocalDateTime.now());
        productDetailRepository.save(detail);
    }

    private ProductDetailResponse mapToResponse(ProductDetail detail) {

        return ProductDetailResponse.builder()
                .detailId(detail.getDetailId())
                .brand(detail.getBrand())
                .model(detail.getModel())
                .color(detail.getColor())
                .ram(detail.getRam())
                .cpu(detail.getCpu())
                .gpu(detail.getGpu())
                .specifications(detail.getSpecifications())
                .build();
    }
}