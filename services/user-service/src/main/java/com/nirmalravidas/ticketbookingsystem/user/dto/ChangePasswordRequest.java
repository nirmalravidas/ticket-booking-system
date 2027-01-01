package com.nirmalravidas.ticketbookingsystem.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(

        @NotBlank(message = "Current password is required")
        String currentPassword,

        @NotBlank(message = "New password is required")
        @Size(min = 0, max = 72, message = "New password must be between 8 to 72 characters")
        String newPassword
) {
}
