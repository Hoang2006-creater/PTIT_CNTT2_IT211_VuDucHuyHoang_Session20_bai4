package com.re.session20_bai4.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private final String SECRET =
            "elearningelearningelearningelearningelearning";

    public String generateAccessToken(String email){

        return Jwts.builder()
                .subject(email)
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 900000
                        )
                )
                .signWith(Keys.hmacShaKeyFor(
                        SECRET.getBytes()
                ))
                .compact();
    }

    public String generateRefreshToken(String email){

        return Jwts.builder()
                .subject(email)
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1209600000L
                        )
                )
                .signWith(Keys.hmacShaKeyFor(
                        SECRET.getBytes()
                ))
                .compact();
    }

    public String extractEmail(String token){

        return Jwts.parser()
                .verifyWith(
                        Keys.hmacShaKeyFor(
                                SECRET.getBytes()
                        )
                )
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}