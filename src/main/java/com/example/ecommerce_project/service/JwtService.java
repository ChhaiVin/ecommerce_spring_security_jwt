package com.example.ecommerce_project.service;

import com.example.ecommerce_project.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private final String SECRET_KEY = "your-super-long-and-secure-secret-key-here-must-be-very-long";

    // បង្កើត Token (រក្សាកូដចាស់របស់អ្នក)
    public String generateToken(User user){
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("role", user.getRole()) // ញាត់ "admin" ឬ "customer" ចូល Token
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // ១ ម៉ោង
                .signWith(getSignKey())
                .compact();
    }

    // ទាញយក Username ចេញពី Token
    public String extractUserName(String token){
        return extractAllClaims(token).getSubject();
    }

    // 🌟 បន្ថែម៖ មុខងារទាញយក Role ពីក្នុង Token
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    // 🌟 បន្ថែម៖ មុខងារទាញយក Claims ទាំងអស់ពីក្នុង Token
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // 🌟 បន្ថែម៖ មុខងារផ្ទៀងផ្ទាត់ភាពត្រឹមត្រូវ និងថ្ងៃផុតកំណត់របស់ Token
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUserName(token);
        final Date expiration = extractAllClaims(token).getExpiration();
        boolean isTokenExpired = expiration.before(new Date());

        return (username.equals(userDetails.getUsername()) && !isTokenExpired);
    }

    public SecretKey getSignKey(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }
}