package com.nirmalravidas.ticketbookingsystem.user.security;

import com.nirmalravidas.ticketbookingsystem.user.config.JwtProperties;
import com.nirmalravidas.ticketbookingsystem.user.entity.User;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey signingKey;
    private final JwtProperties jwtProperties;

    public JwtService(SecretKey signingKey, JwtProperties jwtProperties) {
        this.signingKey = signingKey;
        this.jwtProperties = jwtProperties;
    }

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
}
