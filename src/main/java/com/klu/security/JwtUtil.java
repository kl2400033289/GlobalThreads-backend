package com.klu.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // 🔐 Fixed secret key (IMPORTANT)
    private final String SECRET = "mysecretkeymysecretkeymysecretkey12345"; 
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    // 🔑 Generate Token
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1 day
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // 📧 Extract Email
    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }

    // ⏳ Extract Expiration
    public Date extractExpiration(String token) {
        return getClaims(token).getExpiration();
    }

    // 🔍 Validate Token
    public boolean validateToken(String token) {
        try {
            return extractExpiration(token).after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    // 🔧 Helper Method
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}