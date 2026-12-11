package E_commerWeb.E_Commer.security;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@AllArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        return httpSecurity
                // =========================
                // CORS & CSRF & SESSION
                // =========================
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // =========================
                // AUTHORIZATION RULES
                // =========================
                .authorizeHttpRequests(auth -> auth

                        // 1. PUBLIC ENDPOINTS
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/auth/user").hasRole("ADMIN")
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/product-details").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/product", "/api/product/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/category", "/api/category/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/website-settings","/api/website-settings/**").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/product-details").permitAll()

                        //   ADMIN ENDPOINTS
                        .requestMatchers(HttpMethod.POST, "/api/product", "/api/product/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/product", "/api/product/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/product", "/api/product/**").hasRole("ADMIN")
                        .requestMatchers("/api/category", "/api/category/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/order/*/status").hasRole("ADMIN")

                                                          // Category

                        .requestMatchers(HttpMethod.POST, "/api/category", "/api/category/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/category", "/api/category/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/category", "/api/category/**").hasRole("ADMIN")

                                                           // Setting

                        .requestMatchers(HttpMethod.POST,"/api/website-settings","/api/website-settings/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/api/website-settings","/api/website-settings/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/api/website-settings","/api/website-settings/**").hasRole("ADMI")

                        // 2. CATEGORY ENDPOINTS


                        // 3. PRODUCT ENDPOINTS
                        .requestMatchers(HttpMethod.GET, "/api/product", "/api/product/**").permitAll()
                        .requestMatchers("/api/product", "/api/product/**").hasRole("ADMIN")



                        // 4. PRODUCT IMAGES ENDPOINTS
                        .requestMatchers(HttpMethod.GET, "/api/product-images/**").permitAll()
                        .requestMatchers("/api/product-images/**").authenticated()

                        // 5. CUSTOMER ENDPOINTS

                        .requestMatchers(HttpMethod.GET,"/api/customer", "/api/customer/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/customer", "/api/customer/**").permitAll()
                        .requestMatchers("/api/customer", "/api/customer/**").permitAll()

                        // 6. WEBSITE SETTINGS ENDPOINTS (ADMIN ONLY)
                        .requestMatchers(HttpMethod.GET,"/api/website-settings", "/api/website-setting/**").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/api/website-settings", "/api/website-setting/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST,"/api/website-settings", "/api/website-setting/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/api/website-settings", "/api/website-setting/**").hasRole("ADMIN")
                        .requestMatchers("/api/website-settings", "/api/website-setting/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET,"/api/website-settings","/api/website-settings/**").permitAll()


                        .requestMatchers(HttpMethod.GET,"/api/cart","/api/cart/**").authenticated()
                        .requestMatchers(HttpMethod.POST,"/api/cart","/api/cart/**").authenticated()
                        .requestMatchers(HttpMethod.PUT,"/api/cart","/api/cart/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE,"/api/cart","/api/cart/**").authenticated()

                        // 7. ALL OTHER REQUESTS MUST BE AUTHENTICATED
                        .anyRequest().authenticated()
                )

                // =========================
                // JWT FILTER
                // =========================
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    // =====================================================
    // CORS CONFIGURATION
    // =====================================================
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of(
                "http://localhost:5173",
                "http://localhost:5174"
        ));

        configuration.setAllowedMethods(List.of(
                "GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"
        ));

        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}