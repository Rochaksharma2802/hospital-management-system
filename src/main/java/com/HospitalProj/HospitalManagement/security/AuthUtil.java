//package com.HospitalProj.HospitalManagement.security;
//
//import com.HospitalProj.HospitalManagement.Entity.User;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//
//@Component
//public class AuthUtil {
//
//        //We should not put our secretKey here because if we push the code into prod
//    // the key will be visible to all the user and will be a risk
//
//    @Value("${jwt.secretKey}")
//    private String jwtSecretKey ;
//
//    private SecretKey getSecretKey()
//    {
//        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
//    }
//
//    public String generateAccessToken(User user)
//    {
//
//        return Jwts.builder()
//                .subject(user.getUsername())
//                .claim("UserId", user.getId().toString())
//                .issuedAt(new Date(System.currentTimeMillis()))
//                .expiration(new Date(System.currentTimeMillis() + 15*60*1000))
//                .signWith(getSecretKey())
//                .compact();
//    }
//
//    public String getUsernameFromToken(String token) {
//        Claims claims = Jwts.parser()
//                .verifyWith(getSecretKey())
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//
//        return claims.getSubject();
//    }
//}
