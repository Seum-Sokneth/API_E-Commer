package E_commerWeb.E_Commer.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDetailResponse {

    private Long detailId;

    private String brand;

    private String model;

    private String color;

    private Double ram;

    private String cpu;

    private String gpu;

    private String specifications;
}