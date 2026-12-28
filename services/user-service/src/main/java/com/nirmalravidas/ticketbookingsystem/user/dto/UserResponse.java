package com.nirmalravidas.ticketbookingsystem.user.dto;

import com.nirmalravidas.ticketbookingsystem.user.entity.Role;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id, String firstName, String lastName, String email, String phoneNumber, Role role, Instant createdAt){
    public static UserResponse from(User user){
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRole(),
                user.getCreatedAt()
        );
    }
}
