package E_commerWeb.E_Commer.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@AllArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomerUserDetailService customerUserDetailService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // ==========================================
        // Allow CORS preflight
        // ==========================================
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");

        // ==========================================
        // DEBUG
        // ==========================================
        System.out.println("======================================");
        System.out.println("REQUEST METHOD : " + request.getMethod());
        System.out.println("REQUEST URI    : " + request.getRequestURI());
        System.out.println(
                "AUTH HEADER    : " + (authHeader != null)
        );
        System.out.println("======================================");

        // ==========================================
        // No JWT
        // ==========================================
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            System.out.println("NO JWT TOKEN");

            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            // ==========================================
            // Extract email
            // ==========================================
            String email = jwtService.extractEmail(token);

            System.out.println("JWT EMAIL: " + email);

            if (email != null &&
                    SecurityContextHolder
                            .getContext()
                            .getAuthentication() == null) {

                // ==========================================
                // Load user
                // ==========================================
                UserDetails userDetails =
                        customerUserDetailService
                                .loadUserByUsername(email);

                System.out.println(
                        "USER AUTHORITIES: " +
                                userDetails.getAuthorities()
                );

                // ==========================================
                // Validate JWT
                // ==========================================
                boolean valid =
                        jwtService.idTokenValid(
                                token,
                                userDetails
                        );

                System.out.println(
                        "TOKEN VALID: " + valid
                );

                // ==========================================
                // Create Authentication
                // ==========================================
                if (valid) {

                    UsernamePasswordAuthenticationToken
                            authenticationToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authenticationToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(
                                    authenticationToken
                            );

                    System.out.println(
                            "AUTHENTICATION CREATED"
                    );

                    System.out.println(
                            "FINAL AUTHORITIES: " +
                                    SecurityContextHolder
                                            .getContext()
                                            .getAuthentication()
                                            .getAuthorities()
                    );
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "JWT VALIDATION ERROR: " +
                            e.getClass().getSimpleName() +
                            " - " +
                            e.getMessage()
            );
        }

        // ==========================================
        // Continue filter chain
        // ==========================================
        filterChain.doFilter(request, response);
    }
}