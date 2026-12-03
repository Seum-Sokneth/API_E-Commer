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

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class AuthServiceImp implements AuthService {

    private static final Pattern BCRYPT_HASH =
            Pattern.compile("^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$");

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
        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Email or password is incorrect"));

        String storedPassword = user.getPassword();
        boolean bcryptPassword = storedPassword != null
                && BCRYPT_HASH.matcher(storedPassword).matches();
        boolean passwordMatches;

        if (bcryptPassword) {
            passwordMatches = passwordEncoder.matches(request.getPassword(), storedPassword);
        } else {
            passwordMatches = MessageDigest.isEqual(
                    request.getPassword().getBytes(StandardCharsets.UTF_8),
                    storedPassword == null
                            ? new byte[0]
                            : storedPassword.getBytes(StandardCharsets.UTF_8)
            );

            if (passwordMatches) {
                user.setPassword(passwordEncoder.encode(request.getPassword()));
                userRepository.save(user);
            }
        }

        if (!passwordMatches) {
            throw new BadCredentialsException("Email or password is incorrect");
        }

        String token = jwtService.generateToken(user);
        return userMapper.toAuthResponse(user, token);
    }
}