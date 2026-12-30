package com.nirmalravidas.ticketbookingsystem.user.security;

import com.nirmalravidas.ticketbookingsystem.user.config.JwtProperties;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {
    private final SecretKey signingKey;
    private final JwtProperties jwtProperties;

    public JwtService(SecretKey signingKey, JwtProperties jwtProperties) {
        this.signingKey = signingKey;
        this.jwtProperties = jwtProperties;
    }

    // generate and access token for an authenticated user
    public String generateAccessToken(User user){
        // calculate the token's issue time and expiration time
        Date issuedAt = new Date();
        Date expiration = new Date(issuedAt.getTime() + jwtProperties.accessTokenExpiration());

        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("role", user.getRole())
                .issuedAt(issuedAt)
                .expiration(expiration)
                .signWith(signingKey)
                .compact();
    }

    public long getAccessTokenExpiration(){
        // convert configured token validity from milliseconds to seconds
        return jwtProperties.accessTokenExpiration() / 1000;
    }

    // parse the jwt and verify its signature and expiration
    public Claims extractClaims(String token){
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Extract the user's UUID from the JWT subject
    public UUID extractUserId(String token){
        return UUID.fromString(extractClaims(token).getSubject());
    }

    // extract the user's email from the JWT claims
    public String extractEmail(String token){
        return extractClaims(token).get("email", String.class);
    }

    // check whether the token is valid
    public boolean isTokenValid(String token){
        try {
            extractClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
