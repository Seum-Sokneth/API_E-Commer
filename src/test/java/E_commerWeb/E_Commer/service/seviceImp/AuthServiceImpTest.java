package E_commerWeb.E_Commer.service.seviceImp;

import E_commerWeb.E_Commer.dto.request.LoginRequest;
import E_commerWeb.E_Commer.dto.response.AuthResponse;
import E_commerWeb.E_Commer.enums.Role;
import E_commerWeb.E_Commer.mapper.UserMapper;
import E_commerWeb.E_Commer.model.User;
import E_commerWeb.E_Commer.repository.UserRepository;
import E_commerWeb.E_Commer.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AuthServiceImpTest {

    private UserRepository userRepository;
    private UserMapper userMapper;
    private BCryptPasswordEncoder passwordEncoder;
    private JwtService jwtService;
    private AuthServiceImp authService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userMapper = mock(UserMapper.class);
        passwordEncoder = new BCryptPasswordEncoder();
        jwtService = mock(JwtService.class);
        authService = new AuthServiceImp(userRepository, userMapper, passwordEncoder, jwtService);
    }

    @Test
    void loginUpgradesLegacyPlaintextAdminPasswordAndReturnsAdminToken() {
        User admin = userWithPassword("legacy-password");
        LoginRequest request = new LoginRequest("admin@example.com", "legacy-password");
        AuthResponse expected = new AuthResponse();

        when(userRepository.findByEmail("admin@example.com")).thenReturn(Optional.of(admin));
        when(jwtService.generateToken(admin)).thenReturn("jwt");
        when(userMapper.toAuthResponse(admin, "jwt")).thenReturn(expected);

        AuthResponse actual = authService.login(request);

        assertEquals(expected, actual);
        assertNotEquals("legacy-password", admin.getPassword());
        assertTrue(passwordEncoder.matches("legacy-password", admin.getPassword()));
        assertEquals(Role.ADMIN, admin.getRole());
        verify(userRepository).save(admin);
    }

    @Test
    void loginAcceptsExistingBcryptPasswordWithoutRewritingIt() {
        String encodedPassword = passwordEncoder.encode("secure-password");
        User user = userWithPassword(encodedPassword);
        LoginRequest request = new LoginRequest("admin@example.com", "secure-password");

        when(userRepository.findByEmail("admin@example.com")).thenReturn(Optional.of(user));
        when(jwtService.generateToken(user)).thenReturn("jwt");
        when(userMapper.toAuthResponse(user, "jwt")).thenReturn(new AuthResponse());

        authService.login(request);

        assertEquals(encodedPassword, user.getPassword());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void loginRejectsIncorrectPassword() {
        User user = userWithPassword(passwordEncoder.encode("correct-password"));
        when(userRepository.findByEmail("admin@example.com")).thenReturn(Optional.of(user));

        assertThrows(
                BadCredentialsException.class,
                () -> authService.login(new LoginRequest("admin@example.com", "wrong-password"))
        );
        verify(userRepository, never()).save(any(User.class));
    }

    private User userWithPassword(String password) {
        User user = new User();
        user.setEmail("admin@example.com");
        user.setName("Admin");
        user.setPassword(password);
        user.setRole(Role.ADMIN);
        return user;
    }
}
