package com.nirmalravidas.ticketbookingsystem.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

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
                );
        return http.build();

    }
}
