package com.finwise.authservice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    private final SecretKey key;
    private final long accessTokenSeconds;

    public JwtService(
            @Value("${security.jwt.secret}") String secret,
            @Value("${security.jwt.access-token-seconds:3600}") long accessTokenSeconds
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenSeconds = accessTokenSeconds;
    }

    public String generateAccessToken(String subjectEmail) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(accessTokenSeconds);

        return Jwts.builder()
                .subject(subjectEmail)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .claims(Map.of("scope", "USER"))
                .signWith(key, Jwts.SIG.HS256)   // ✅ doğru kullanım (0.12.x)
                .compact();
    }

    public Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)               // ✅ SecretKey ile
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getSubjectEmail(String token) {
        return parseClaims(token).getSubject();
    }
}
