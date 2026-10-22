package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.ContactChannelRequest;
import E_commerWeb.E_Commer.dto.response.ContactChannelResponse;
import E_commerWeb.E_Commer.service.sevice.ContactChannelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Contains the correct Spring @RequestBody

import java.util.List;

@RestController
@RequestMapping("/api/contact-channels")
@RequiredArgsConstructor
public class ContactChannelController {

    private final ContactChannelService contactChannelService;

    @PostMapping
    public ResponseEntity<ContactChannelResponse> createContactChannel(
            @Valid @ModelAttribute ContactChannelRequest request) { // Uses Spring's @RequestBody now
        ContactChannelResponse response = contactChannelService.createContactChannel(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactChannelResponse> getContactChannelById(@PathVariable Long id) {
        ContactChannelResponse response = contactChannelService.getContactChannelById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ContactChannelResponse>> getAllContactChannels() {
        List<ContactChannelResponse> response = contactChannelService.getAllContactChannels();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactChannelResponse> updateContactChannel(
            @PathVariable Long id,
            @Valid @RequestBody ContactChannelRequest request) {
        ContactChannelResponse response = contactChannelService.updateContactChannel(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContactChannel(@PathVariable Long id) {
        contactChannelService.deleteContactChannel(id);
        return ResponseEntity.noContent().build();
    }
}