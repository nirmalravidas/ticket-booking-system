package com.nirmalravidas.ticketbookingsystem.user.controller;

import com.nirmalravidas.ticketbookingsystem.user.dto.*;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.service.AuthenticationService;
import com.nirmalravidas.ticketbookingsystem.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;
    private final AuthenticationService authenticationService;

    public UserController(UserService userService, AuthenticationService authenticationService){
        this.userService = userService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest request){
        User user = userService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
        LoginResponse response = authenticationService.login(request);
        return ResponseEntity.ok(response);
    }

    // return the profile of the currently authenticated user
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(Authentication authentication){
        UUID userId = (UUID) authentication.getPrincipal();
        User user = userService.getCurrentUser(userId);
        return ResponseEntity.ok(UserResponse.from(user));
    }

    // Retrieve a paginated list of users. Only ADMIN can access this endpoint
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserResponse>> getAllUsers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){

        if(page < 0 || size < 1 || size > 100){
            throw new IllegalArgumentException("Page must be non-negative and size must be between 1 and 100");
        }

        Pageable pageable = PageRequest.of(page, size);

        Page<UserResponse> users = userService.getAllUsers(pageable).map(UserResponse::from);

        return ResponseEntity.ok(users);
    }

    // Retrieve user by their unique ID
    // Accessible only to administrators
    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID userId){
        User user = userService.getUserById(userId);

        return ResponseEntity.ok(UserResponse.from(user));
    }

    /**
     * Updates the enabled/disabled status of a user.
     * Accessible only to administrators.
     */
    @PatchMapping("/{userId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateUserStatus(
            @PathVariable UUID userId,
            @Valid @RequestBody UpdateUserStatusRequest request
    ){
        User user = userService.updateUserStatus(userId, request.enabled());

        return ResponseEntity.ok(UserResponse.from(user));
    }

    // Update the profile of the currently authenticated user.
    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateProfile(
            Authentication authentication,
            @Valid @RequestBody UpdateProfileRequest request
    ){
        // Extract the authenticated user's UUID from security context.
        UUID userId = (UUID) authentication.getPrincipal();

        // Update the user's permitted profile details.
        User updateUser = userService.updateProfile(userId, request);

        return ResponseEntity.ok(UserResponse.from(updateUser));
    }

    

}
