package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.WebsiteSettingRequest;
import E_commerWeb.E_Commer.dto.response.WebsiteSettingResponse;

import java.util.List;

public interface WebsiteSettingService {

    WebsiteSettingResponse create(WebsiteSettingRequest request);

    WebsiteSettingResponse getById(Long id);

    List<WebsiteSettingResponse> getAll();

    WebsiteSettingResponse update(Long id, WebsiteSettingRequest request);

    void delete(Long id);
}