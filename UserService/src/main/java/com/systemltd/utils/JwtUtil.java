package com.systemltd.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256); // Or load from config
    private final long expirationMs = 3600000; // 1 hour

    public String generateToken(String email, String role) {
        Map<String,String> claims=new HashMap();
        claims.put("name","rizwan");
        claims.put("name1","rizwan");
        claims.put("name2","rizwan");
        claims.put("role",role);

        return Jwts.builder()
                .setSubject(email)
                .claim("data", claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(key)
                .compact();
    }

 }
