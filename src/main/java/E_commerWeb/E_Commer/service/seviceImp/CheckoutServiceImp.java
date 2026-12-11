package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.CheckoutRequest;
import E_commerWeb.E_Commer.dto.response.CheckoutResponse;
import E_commerWeb.E_Commer.mapper.CheckoutMapper;
import E_commerWeb.E_Commer.service.sevice.CheckoutService;
import E_commerWeb.E_Commer.service.sevice.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CheckoutServiceImp implements CheckoutService {

    private final OrderService orderService;
    private final CheckoutMapper checkoutMapper;

    @Override
    public CheckoutResponse checkout(CheckoutRequest request) {
        return checkoutMapper.mapToResponse(orderService.checkout(request));
    }
}
