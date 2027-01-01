package com.nirmalravidas.ticketbookingsystem.user.service;

import com.nirmalravidas.ticketbookingsystem.user.dto.LoginRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.LoginResponse;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.repository.UserRepository;
import com.nirmalravidas.ticketbookingsystem.user.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request){
        // Normalize email to ensure case-insensitive authentication.
        String email = request.email().trim().toLowerCase(Locale.ROOT);

        // Retrieve the user or reject invalid credentials.
        User user = userRepository.findByEmail(email).orElseThrow(() ->
                new BadCredentialsException("Invalid email or password")
        );

        // verify the submitted password against the stored Bcrypt hash
        if (!passwordEncoder.matches(request.password(), user.getPassword())){
            throw new BadCredentialsException("Invalid email or password");
        }

        // prevent disabled accounts form obtaining access token
        if (!user.isEnabled()){
            throw new BadCredentialsException("Invalid email or password");
        }

        String accessToken = jwtService.generateAccessToken(user);

        return new LoginResponse(accessToken, "Bearer", jwtService.getAccessTokenExpiration());
    }
}
