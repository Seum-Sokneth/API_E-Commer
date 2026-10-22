package E_commerWeb.E_Commer.dto.response;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    private Long totalProducts;

    private Long totalCustomers;

    private Long totalOrders;

    private Long totalPayments;

    private BigDecimal totalRevenue;
}