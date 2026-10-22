package E_commerWeb.E_Commer.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDetailRequest {

    @Size(max = 100)
    private String brand;

    @Size(max = 100)
    private String model;

    @Size(max = 50)
    private String color;

    private Double ram;

    @Size(max = 100)
    private String cpu;

    @Size(max = 100)
    private String gpu;

    private String specifications;
}