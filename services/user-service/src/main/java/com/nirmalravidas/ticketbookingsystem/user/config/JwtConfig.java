package com.nirmalravidas.ticketbookingsystem.user.config;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;


@Configuration
public class JwtConfig {

    @Bean
    public SecretKey jwtSigningKey(JwtProperties jwtProperties){

        // Decode the Base64-encoded secret into its original byte array.
        byte[] keyBytes = Decoders.BASE64URL.decode(jwtProperties.secret());

        // Create an HMAC signing key used to sign and verify JWT tokens.
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
