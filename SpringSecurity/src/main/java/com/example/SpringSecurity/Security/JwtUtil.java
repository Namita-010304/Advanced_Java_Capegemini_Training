package com.example.SpringSecurity.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private Long expiration;
    private Key getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    public String generateToken(String userName, String role) {
        return Jwts.builder()
                .subject(userName)
                .claim("role",role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(getSigningKey())
                .compact();
    }
    public String extractUserName(String token){
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public String extractUserRole(String token){
        return getClaims(token).get("role",String.class);
    }
    public boolean validateToken(String token){
        try{
            getClaims(token);
            return true;
        }catch (JwtException e){
            return false;
        }
    }

}
