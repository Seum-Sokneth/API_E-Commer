package E_commerWeb.E_Commer.service.sevice;

import E_commerWeb.E_Commer.dto.request.LoginRequest;
import E_commerWeb.E_Commer.dto.request.RegisterRequest;
import E_commerWeb.E_Commer.dto.response.AuthResponse;

import java.util.List;


public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse register(RegisterRequest request);
    List<AuthResponse> getAll();
}