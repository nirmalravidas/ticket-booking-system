package com.nirmalravidas.ticketbookingsystem.user.controller;

import com.nirmalravidas.ticketbookingsystem.user.dto.UpdateUserStatusRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.UserResponse;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.service.AdminUserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminUserController {
    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService) {
        this.adminUserService = adminUserService;
    }

    // Retrieve a paginated list of users. Only ADMIN can access this endpoint
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserResponse>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){

        if(page < 0 || size < 1 || size > 100){
            throw new IllegalArgumentException("Page must be non-negative and size must be between 1 and 100");
        }

        Pageable pageable = PageRequest.of(page, size);

        Page<UserResponse> users = adminUserService.getAllUsers(pageable).map(UserResponse::from);

        return ResponseEntity.ok(users);
    }

    // Retrieve user by their unique ID
    // Accessible only to administrators
    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID userId){
        User user = adminUserService.getUserById(userId);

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
        User user = adminUserService.updateUserStatus(userId, request.enabled());

        return ResponseEntity.ok(UserResponse.from(user));
    }
}
