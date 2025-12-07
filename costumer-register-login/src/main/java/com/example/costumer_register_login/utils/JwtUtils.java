package com.example.costumer_register_login.utils;

import com.example.costumer_register_login.entity.Customer;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {
    private final String SECRET="my-super-sercret-keyhfkjshfkdjfhsdk";
    private final SecretKey key= Keys.hmacShaKeyFor(SECRET.getBytes());
    private final long EXPIRATION_TIME=1000*60*60;
    public String generateToken(String email)
    {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    public String extractUsername(String token)
    {
        return extractClaims(token).getSubject();
    }
    //extracting the  jwt object and returning so that any one can use it to extract information
    public Claims extractClaims(String token)
    {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String email, UserDetails userDetails, String token) {
        return email.equals(((Customer)userDetails).getEmail())&& !isTokenExpired(token);
    }
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }
}
