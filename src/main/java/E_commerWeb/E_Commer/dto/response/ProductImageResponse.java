package E_commerWeb.E_Commer.dto.response;


import lombok.*;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductImageResponse {

    private Long productId;

    private List<ImageResponse> images;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ImageResponse {

        private Long imageId;

        private String imageUrl;
    }
}
