package com.nirmalravidas.ticketbookingsystem.user.controller;

import com.nirmalravidas.ticketbookingsystem.user.dto.RegisterRequest;
import com.nirmalravidas.ticketbookingsystem.user.dto.UserResponse;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import com.nirmalravidas.ticketbookingsystem.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest request){
        User user = userService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from(user));
    }
}
