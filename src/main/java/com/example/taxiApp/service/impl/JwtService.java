package com.example.taxiApp.service.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

import com.example.taxiApp.models.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {
    @Value(value = "${spring.security.secret}")
    private String secret = "secret";

    @Value("${jwt.expiration}")
    private long expiration;
    public boolean isAccessToken(String token) {
        DecodedJWT decoded = verifyToken(token);
        String type = decoded.getClaim("type_of_token").asString();
        return "access".equals(type);
    }
    public String extractUsername(String token) {
        return verifyToken(token).getSubject();
    }

    public DecodedJWT verifyToken(String token) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        JWTVerifier verifier = JWT.require(algorithm).build();
        return verifier.verify(token);
    }
    public boolean isRefreshToken(String token) {
        DecodedJWT decoded = verifyToken(token);
        String type = decoded.getClaim("type_of_token").asString();
        return "refresh".equals(type);
    }
    public String generateToken(Users users, String type) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        long duration = type.equals("access") ? expiration : expiration * 2;
        Date now = new Date();
        Date expiresAt = new Date(now.getTime() + duration);

        return JWT.create()
                .withSubject(users.getUsername())
                .withClaim("authorities", users.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList())
                .withClaim("type_of_token", type)
                .withIssuedAt(now)
                .withExpiresAt(expiresAt)
                .sign(algorithm);
    }
}
