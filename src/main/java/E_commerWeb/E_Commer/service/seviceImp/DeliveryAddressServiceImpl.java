package E_commerWeb.E_Commer.service.seviceImp;
import E_commerWeb.E_Commer.dto.request.DeliveryAddressRequest;
import E_commerWeb.E_Commer.dto.response.DeliveryAddressResponse;
import E_commerWeb.E_Commer.mapper.DeliveryAddressMapper;
import E_commerWeb.E_Commer.model.Customer;
import E_commerWeb.E_Commer.model.DeliveryAddress;
import E_commerWeb.E_Commer.repository.CustomerRepository;
import E_commerWeb.E_Commer.repository.DeliveryAddressRepository;
import E_commerWeb.E_Commer.service.sevice.DeliveryAddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryAddressServiceImpl implements DeliveryAddressService {

    private final DeliveryAddressRepository addressRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryAddressMapper addressMapper;

    @Override
    public DeliveryAddressResponse createAddress(DeliveryAddressRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + request.getCustomerId()));

        DeliveryAddress address = addressMapper.toEntity(request, customer);
        DeliveryAddress savedAddress = addressRepository.save(address);

        return addressMapper.toResponse(savedAddress);
    }

    @Override
    @Transactional(readOnly = true)
    public DeliveryAddressResponse getAddressById(Long addressId) {
        DeliveryAddress address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Delivery Address not found with ID: " + addressId));
        return addressMapper.toResponse(address);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryAddressResponse> getAddressesByCustomerId(Long customerId) {
        return addressRepository.findByCustomer_CustomerId(customerId).stream()
                .map(addressMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryAddressResponse> getAllAddresses() {
        return addressRepository.findAll().stream()
                .map(addressMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DeliveryAddressResponse updateAddress(Long addressId, DeliveryAddressRequest request) {
        DeliveryAddress address = addressRepository.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Delivery Address not found with ID: " + addressId));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + request.getCustomerId()));

        addressMapper.updateEntityFromRequest(address, request, customer);
        DeliveryAddress updatedAddress = addressRepository.save(address);

        return addressMapper.toResponse(updatedAddress);
    }

    @Override
    public void deleteAddress(Long addressId) {
        if (!addressRepository.existsById(addressId)) {
            throw new RuntimeException("Delivery Address not found with ID: " + addressId);
        }
        addressRepository.deleteById(addressId);
    }
}
