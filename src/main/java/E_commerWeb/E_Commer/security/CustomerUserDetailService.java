package E_commerWeb.E_Commer.security;

import E_commerWeb.E_Commer.model.User;
import E_commerWeb.E_Commer.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerUserDetailService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found with email: " + email)
                );

        String roleName = user.getRole().name();

        // ធានាថានឹងមាន Prefix "ROLE_" តែមួយគត់ជានិច្ច
        String formattedRole = roleName.startsWith("ROLE_") ? roleName : "ROLE_" + roleName;

        System.out.println("=================================");
        System.out.println("USER EMAIL : " + user.getEmail());
        System.out.println("USER ROLE  : " + roleName);
        System.out.println("FORMATTED  : " + formattedRole);
        System.out.println("=================================");

        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .authorities(List.of(new SimpleGrantedAuthority(formattedRole)))
                        .build();

        System.out.println("AUTHORITIES: " + userDetails.getAuthorities());
        System.out.println("=================================");

        return userDetails;
    }
}