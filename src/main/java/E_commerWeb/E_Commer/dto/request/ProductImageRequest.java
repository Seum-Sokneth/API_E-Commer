package E_commerWeb.E_Commer.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImageRequest {

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Images are required")
    private List<MultipartFile> images;


}
