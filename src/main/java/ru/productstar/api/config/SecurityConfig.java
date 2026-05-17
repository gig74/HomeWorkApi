package ru.productstar.api.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import ru.productstar.api.service.CustomUserDetailsService;
import ru.productstar.api.service.UserService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() { // Spring автоматически находит по умолчанию bean PasswordEncoder.class
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(UserService userService) { // Может использоваться по умолчанию. При желании - можно прописать в AuthenticationManagerBuilder
        return new CustomUserDetailsService(userService);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity, UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) throws Exception {
        httpSecurity.csrf(AbstractHttpConfigurer::disable) //отключаем защиту от csrf-атак (для REST возможно и не нужна защита от CSRF-атак)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/api/books/public").permitAll() // Запросы по этому пути не требуют аутентификацию
                        .requestMatchers("/api/users").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers("/api/users/**").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.POST,"/api/books").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.POST,"/api/books/**").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.PUT,"/api/books").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.PUT,"/api/books/**").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.DELETE,"/api/books").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.DELETE,"/api/books/**").hasAuthority("PERM_LIBRARIAN")
                        .requestMatchers(HttpMethod.GET,"/api/books").hasAuthority("PERM_READER")
                        .requestMatchers(HttpMethod.GET,"/api/books/**").hasAuthority("PERM_READER")
                        .requestMatchers("/api/oauth/**", "/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                        .anyRequest().authenticated() // Все остальные запросы требуют аутентификаци
                )
                .httpBasic(httpBasic -> httpBasic
                        .realmName("HomeWorkApi")
                        .authenticationEntryPoint(customAuthenticationEntryPoint())
                )
                .exceptionHandling(exceptions -> exceptions
                        .accessDeniedHandler(customAccessDeniedHandler())     // Обработка 403
                        .authenticationEntryPoint(customAuthenticationEntryPoint()) // Обработка 401
                )
        ;
        return httpSecurity.build();
    }

    @Bean
    public AuthenticationEntryPoint customAuthenticationEntryPoint() {
        return (HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) -> {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);

            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            errorResponse.put("status", HttpStatus.UNAUTHORIZED.value());
            errorResponse.put("error", "Unauthorized");
            errorResponse.put("message", "Authentication required. Please provide valid credentials.");
            errorResponse.put("path", request.getRequestURI());

            new ObjectMapper().writeValue(response.getOutputStream(), errorResponse);
        };
    }

    @Bean
    public AccessDeniedHandler customAccessDeniedHandler() {
        return (request, response, accessDeniedException) -> {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);

            Map<String, Object> error = new HashMap<>();
            error.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            error.put("status", 403);
            error.put("error", "Forbidden");
            error.put("message", "Access Denied: " + accessDeniedException.getMessage());
            error.put("path", request.getRequestURI());

            new ObjectMapper().writeValue(response.getOutputStream(), error);
        };
    }
}
