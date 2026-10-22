package E_commerWeb.E_Commer.service.sevice;


import E_commerWeb.E_Commer.dto.request.CheckoutRequest;
import E_commerWeb.E_Commer.dto.request.CustomerRequest;
import E_commerWeb.E_Commer.dto.response.CustomerResponse;
import E_commerWeb.E_Commer.model.Customer;

import java.util.List;

public interface CustomerService {

    CustomerResponse create(CustomerRequest request);

    CustomerResponse getById(Long id);

    List<CustomerResponse> getAll();

    CustomerResponse update(Long id, CustomerRequest request);

    void delete(Long id);
}
