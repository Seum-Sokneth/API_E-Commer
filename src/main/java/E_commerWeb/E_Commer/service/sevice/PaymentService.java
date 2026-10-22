package E_commerWeb.E_Commer.service.sevice;


import E_commerWeb.E_Commer.dto.request.PaymentRequest;
import E_commerWeb.E_Commer.dto.response.PaymentResponse;

import java.util.List;

public interface PaymentService {

    PaymentResponse create(PaymentRequest request);

    PaymentResponse getById(Long id);

    List<PaymentResponse> getAll();

    PaymentResponse update(Long id, PaymentRequest request);

    void delete(Long id);
}
