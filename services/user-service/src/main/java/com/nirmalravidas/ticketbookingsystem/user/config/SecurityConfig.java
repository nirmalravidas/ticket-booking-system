package com.nirmalravidas.ticketbookingsystem.user.config;

import com.nirmalravidas.ticketbookingsystem.user.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                // disable CSRF because this service exposes a stateless REST API
                .csrf(AbstractHttpConfigurer::disable)

                // define which endpoints are publicly accessible
                .authorizeHttpRequests(auth -> auth
                        // Allow users to register without authentication
                        .requestMatchers("/api/v1/users/register").permitAll()

                        // Allow users to login without authentication
                        .requestMatchers("/api/v1/users/login").permitAll()

                        // Allow health checks without authentication
                        .requestMatchers("/actuator/health").permitAll()

                        // Require authentication for all remaining endpoints
                        .anyRequest().authenticated()
                )

                // disable http sessions; authentication will be handled using JWT
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // validate jwt before Spring Security processes username/password authentication
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();

    }
}
