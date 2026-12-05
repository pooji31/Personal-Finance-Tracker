package com.example.financetracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Security Configuration class defining HTTP authorization rules.
 * 
 * @Configuration marks this as a configuration class.
 * @EnableWebSecurity enables Spring Security web security support.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configures the SecurityFilterChain bean defining access rules for HTTP endpoints.
     * Uses the modern, non-deprecated Spring Security 6 / Spring Boot 3 lambda DSL configuration.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Disable CSRF (Cross-Site Request Forgery) since REST APIs use stateless auth (HTTP Basic / tokens)
            .csrf(AbstractHttpConfigurer::disable)

            // 2. Define URL authorization rules
            .authorizeHttpRequests(auth -> auth
                // Allow public access to registration endpoint
                .requestMatchers(HttpMethod.POST, "/api/auth/register").permitAll()
                // Allow public access to static frontend assets (HTML, CSS, JS)
                .requestMatchers("/", "/index.html", "/style.css", "/app.js", "/favicon.ico").permitAll()
                // All other endpoints require authentication
                .anyRequest().authenticated()
            )

            // 3. Enable HTTP Basic Authentication with custom entry point to suppress native browser login popup
            .httpBasic(basic -> basic.authenticationEntryPoint((request, response, authException) -> {
                response.setStatus(jakarta.servlet.http.HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"status\":401,\"error\":\"Unauthorized\",\"message\":\"Invalid username or password\"}");
            }));

        return http.build();
    }
}
