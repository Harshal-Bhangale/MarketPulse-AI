package com.marketpulse.auth_service.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final Logger log = LoggerFactory.getLogger(JwtUtil.class);

    @Value("${jwt.secret}")
    private String secret;

   private Key getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username, String role) {
        log.debug("Generating JWT for username={}, role={}", username, role);
        return Jwts.builder()   
                .setSubject(username)   
                .claim("role", role)    
                .setIssuedAt(new Date())    
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) 
                .signWith(getKey(), SignatureAlgorithm.HS256)  
                .compact(); 
    }
}








// JWT is used for Authentication(username - WHO is the user?) + Authorization(role - What user can do?)
// This method is creating a JWT token which contains - Identity + Permissions + Security

//Start creating a token step by step
//main identity of user
//Extra data inside JWT
//Track when token was created
//Token auto-expires
// Header + Payload created; Combined -> hashed using Secret key and HS256 algorithm = Signature Generated
//Convert everything into String