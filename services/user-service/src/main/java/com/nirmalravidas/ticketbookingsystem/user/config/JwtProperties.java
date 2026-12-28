package com.nirmalravidas.ticketbookingsystem.user.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ticketbookingsystem.security.jwt")
public record JwtProperties(String secret, long accessTokenExpiration) {
}
