package E_commerWeb.E_Commer.mapper;


import E_commerWeb.E_Commer.model.User;
import org.springframework.stereotype.Component;
import E_commerWeb.E_Commer.dto.response.AuthResponse;


@Component
public class UserMapper {

    public AuthResponse toAuthResponse(User user, String token) {

        return new AuthResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                token
        );
    }
}