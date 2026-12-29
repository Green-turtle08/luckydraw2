package com.greentortoise.luckydraw2.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Component
public class Jwt {
    private final SecretKey key = Keys.hmacShaKeyFor("GreenTortoiseAndHisFriends03070815".getBytes(StandardCharsets.UTF_8));
    
    public String generate(String username,List<String> roles){
        Date date = new Date();
        Date expiry = new Date(date.getTime()+60*1000*60*24);
        return Jwts.builder()
            .subject(username)
            .claim("roles", roles)
            .issuedAt(date)
            .expiration(expiry)
            .signWith(key)
            .compact();
    }
    public Claims prase(String token){
        return Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
            .getPayload();
            
    }
}
