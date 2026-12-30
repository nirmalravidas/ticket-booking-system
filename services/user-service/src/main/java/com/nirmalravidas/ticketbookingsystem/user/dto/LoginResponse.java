package com.nirmalravidas.ticketbookingsystem.user.dto;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn
){

}
