package com.nirmalravidas.ticketbookingsystem.user.controller;

import com.nirmalravidas.ticketbookingsystem.user.dto.UpdateProfileRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.UserResponse;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.service.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserProfileController {
    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    // return the profile of the currently authenticated user
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(Authentication authentication){
        UUID userId = (UUID) authentication.getPrincipal();
        User user = userProfileService.getCurrentUser(userId);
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
        User updateUser = userProfileService.updateProfile(userId, request);

        return ResponseEntity.ok(UserResponse.from(updateUser));
    }
}
