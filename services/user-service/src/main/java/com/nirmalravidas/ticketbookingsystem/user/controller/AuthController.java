package com.nirmalravidas.ticketbookingsystem.user.controller;

import com.nirmalravidas.ticketbookingsystem.user.dto.LoginRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.LoginResponse;
import com.nirmalravidas.ticketbookingsystem.user.dto.RegisterRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.UserResponse;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.service.AuthenticationService;
import com.nirmalravidas.ticketbookingsystem.user.service.UserRegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserRegistrationService userRegistrationService;
    private final AuthenticationService authenticationService;

    public AuthController(UserRegistrationService userRegistrationService, AuthenticationService authenticationService) {
        this.userRegistrationService = userRegistrationService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest request){
        User user = userRegistrationService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
        LoginResponse response = authenticationService.login(request);
        return ResponseEntity.ok(response);
    }


}
