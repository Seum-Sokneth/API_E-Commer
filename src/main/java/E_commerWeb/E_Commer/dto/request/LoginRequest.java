package E_commerWeb.E_Commer.dto.request;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class LoginRequest extends BaseEntity {

    @Column(unique = true)
    private String email;
    private String password;
}
