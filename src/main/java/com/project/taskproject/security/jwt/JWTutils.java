package com.project.taskproject.security.jwt;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.project.taskproject.security.config.CustomUserDetailservice;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

@Component
public class JWTutils {
	
	@Autowired
	private CustomUserDetailservice userDetailservice;

    private static final String SECRET_KEY = "Vcb9E3Iu3Zf0UoeKwW91vmMiHrYIRgZSL+u4X3vx9vPmt5ctN7i4Q7BdKVRdG3RwCJz2eU6byJ4zMBqGIRhAKg=="; // use 32+ chars for HS256

    
//    private Key getSignKey() {
//        // Convert the secret string into a 512-bit key for HS512
//        byte[] keyBytes = Decoders.BASE64.decode(
//                java.util.Base64.getEncoder().encodeToString(SECRET_KEY.getBytes())
//        );
//        return Keys.hmacShaKeyFor(keyBytes);
//    }

    public String generateToken(Authentication authentication) {
    	String email = authentication.getName();
    	UserDetails userDetails = userDetailservice.loadUserByUsername(email);
    	
        return Jwts.builder()
                .claims(getClaims(userDetails))
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hour
                .signWith(SignatureAlgorithm.HS512,SECRET_KEY)
                .compact();
    }

    public String getEmailFromToken(String token) {
    	
        Claims claims = Jwts.parser().setSigningKey(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        System.out.println("insids claims 1");

        return claims.getSubject();
    }

    public Map<String, Object> getClaims(UserDetails userDetails) {
    	System.out.println("insids claims");
    	
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getAuthorities());
        
        System.out.println("insids claims 1");
        return claims;
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
