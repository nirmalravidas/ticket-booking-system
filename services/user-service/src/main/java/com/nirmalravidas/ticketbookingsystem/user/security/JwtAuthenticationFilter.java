package com.nirmalravidas.ticketbookingsystem.user.security;

import com.nirmalravidas.ticketbookingsystem.user.entity.Role;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // Read the Authorization header from the incoming request
        String authorizationHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        // continue without authentication if no Bearer token is provided
        if(authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")){
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorizationHeader.substring(7);

        try {
            // Validate the token an extract its claims.
            Claims claims = jwtService.extractClaims(token);

            UUID userId = UUID.fromString(claims.getSubject());
            String email = claims.get("email", String.class);
            Role role = Role.valueOf(claims.get("role", String.class));

            // create the authority associated with the user's role
            SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_"+role.name());

            // Create an unauthenticate principal for Spring Security
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userId, null, List.of(authority));

            authentication.setDetails(email);

            // Store authentication for the current request
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (Exception e) {
            // clear the security context when the supplied token is invalid
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }

}
























