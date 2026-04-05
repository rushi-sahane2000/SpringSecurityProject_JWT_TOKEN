package com.cfs.SecurityProjectP04.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.parameters.P;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private Long jwtExpirationTime;


    public String generateToken(String userName)
    {

        return  generateToken(new HashMap<>(),userName);
    }

    private  String generateToken(Map<String, Object> extraClaims, String userName) {
        return Jwts.builder()
                .claims(extraClaims)
                .subject(userName)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+jwtExpirationTime))
                .signWith(getSignKey())
                .compact();

    }

    public String extractUserName(String token){
        return  extractClaims(token, Claims::getSubject);

    }

    private <T> T extractClaims(String token, Function<Claims,T> claimsTFunction) {
       final Claims claims=extractAllClaims(token);
       return claimsTFunction.apply(claims);
    }


  public boolean isTokenValid(String token, UserDetails userDetails)
  {
      final  String userName=extractUserName(token);
      return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
  }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token)
    {
        return extractClaims(token,Claims::getExpiration);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }


    public SecretKey getSignKey()
    {
        byte[] bytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(bytes);

    }

    public Long getJwtExpirationTime()
    {
        return  jwtExpirationTime;
    }
}
