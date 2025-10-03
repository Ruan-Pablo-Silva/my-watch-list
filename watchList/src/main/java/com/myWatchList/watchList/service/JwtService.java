package com.myWatchList.watchList.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

@Service
public class JwtService {
    private static final String SECRET = "mySuperSecretKey_ThatIsAtLeast32CharsLong!";
    private static final long EXPIRATION = 1000 * 60 * 60;

    private SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String username) {
        long now = System.currentTimeMillis();
        return io.jsonwebtoken.Jwts.builder()
                .subject(username)
                .issuedAt(new java.util.Date(now))
                .expiration(new java.util.Date(now + EXPIRATION))
                .signWith(key)
                .compact();
    }

    public String extractUserName(String token) {
    	return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
