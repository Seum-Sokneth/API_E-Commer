package E_commerWeb.E_Commer.controller;

import E_commerWeb.E_Commer.dto.request.LoginRequest;
import E_commerWeb.E_Commer.dto.request.RegisterRequest;
import E_commerWeb.E_Commer.dto.response.AuthResponse;


import E_commerWeb.E_Commer.service.sevice.AuthService;
import jakarta.validation.Valid;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;


    // =========================
    // REGISTER
    // =========================

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {

        AuthResponse response =
                authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    // =========================
    // LOGIN
    // =========================

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        AuthResponse response =
                authService.login(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user")
    public  ResponseEntity<List<AuthResponse>> getAll(){
        List<AuthResponse> authResponses = authService.getAll();
        return ResponseEntity.ok(authResponses);
    }

}