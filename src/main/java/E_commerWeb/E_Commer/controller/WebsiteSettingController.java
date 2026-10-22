package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.WebsiteSettingRequest;
import E_commerWeb.E_Commer.dto.response.WebsiteSettingResponse;
import E_commerWeb.E_Commer.service.sevice.WebsiteSettingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/website-settings")
@RequiredArgsConstructor
public class WebsiteSettingController {

    private final WebsiteSettingService websiteSettingService;

    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<WebsiteSettingResponse> create(
            @Valid @ModelAttribute WebsiteSettingRequest request
    ) {

        return ResponseEntity.ok(
                websiteSettingService.create(request)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebsiteSettingResponse> getById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                websiteSettingService.getById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<WebsiteSettingResponse>> getAll() {

        return ResponseEntity.ok(
                websiteSettingService.getAll()
        );
    }

    @PutMapping(
            value = "/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<WebsiteSettingResponse> update(
            @PathVariable Long id,
            @Valid @ModelAttribute WebsiteSettingRequest request
    ) {

        return ResponseEntity.ok(
                websiteSettingService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        websiteSettingService.delete(id);

        return ResponseEntity.noContent().build();
    }
}