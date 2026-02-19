
package com.example.hrms.security;

import com.example.hrms.model.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.stream.Collectors;

@Service
public class JwtService {

  private final Key key;
  private final long expirationMs;

  public JwtService(
      @Value("${app.jwt.secret}") String secret,
      @Value("${app.jwt.expiration-ms}") long expirationMs
  ) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirationMs = expirationMs;
  }

  public String generateToken(User user) {
    Date now = new Date();
    Date expiry = new Date(now.getTime() + expirationMs);

    String roles = user.getRoles()
        .stream()
        .map(r -> r.getName().name())
        .collect(Collectors.joining(","));

    return Jwts.builder()
        .setSubject(user.getEmail())
        .claim("roles", roles)
        .setIssuedAt(now)
        .setExpiration(expiry)
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String extractUsername(String token) {
    return parseClaims(token).getBody().getSubject();
  }

  public boolean isTokenValid(String token, String username) {
    String subject = extractUsername(token);
    return subject.equals(username) && !isTokenExpired(token);
  }

  private boolean isTokenExpired(String token) {
    Date exp = parseClaims(token).getBody().getExpiration();
    return exp.before(new Date());
  }

  private Jws<Claims> parseClaims(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(key)
        .build()
        .parseClaimsJws(token);
  }
}


