package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.LoginRequest;
import E_commerWeb.E_Commer.dto.request.RegisterRequest;

import E_commerWeb.E_Commer.dto.response.AuthResponse;
import E_commerWeb.E_Commer.enums.Role;
import E_commerWeb.E_Commer.mapper.UserMapper;
import E_commerWeb.E_Commer.model.User;
import E_commerWeb.E_Commer.repository.UserRepository;

import E_commerWeb.E_Commer.security.JwtService;
import E_commerWeb.E_Commer.service.sevice.AuthService;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImp implements AuthService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;


    // =========================
    // REGISTER
    // =========================
    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // Always register as USER
        user.setRole(Role.USER);

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        User savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser);

        return userMapper.toAuthResponse(
                savedUser,
                token
        );
    }

    @Override
    public List<AuthResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> {
                    AuthResponse response = new AuthResponse();

                    response.setId(user.getId());
                    response.setName(user.getName());
                    response.setEmail(user.getEmail());
                    response.setRole(user.getRole());

                    return response;
                })
                .toList();
    }


    // =========================
    // LOGIN
    // =========================
    @Override
    public AuthResponse login(LoginRequest request) {
        // Find user
        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Email or password is incorrect"
                        )
                );
        // Check password
        boolean passwordMatch =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );
        if (!passwordMatch) {
            throw new RuntimeException(
                    "Email or password is incorrect"
            );
        }
        // Generate JWT
        String token =
                jwtService.generateToken(user);

        // Return response
        return userMapper.toAuthResponse(
                user,
                token
        );
    }
}