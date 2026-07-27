package com.incidentreport.incident_report.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Claims;

//import javax.crypto.spec.HKDFParameterSpec;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private static final String SECRET_KEY =
            "mi_clave_super_secreta_para_desarrollo_123456789123456789";

    private Key getSigningKey() {
//        hmacShaKeyFor - crea la clave secreta necesaria para firmar o verificar tokens JWT
        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateAccessToken(String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000L * 60 * 15
                        )
                )
                .signWith(
                        getSigningKey(),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }
    public String generateRefreshToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000L * 60 * 60 * 24 * 7
                        )
                )
                .signWith(
                        getSigningKey(),
                        SignatureAlgorithm.HS256
                )
                .compact();

    }
    public String extractUsername(String token){
        Claims claims = Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
//        return Jwts.parser()
//                .setSigningKey(getSigningKey())
//                .parseClaimsJws(token)
//                .getBody()
//                .getSubject();
    }


    public boolean isTokenValid(String token,
                                String email){
        String username =
                extractUsername(token);

        return username.equals(email);
    }

    public String extractRole(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(getSigningKey())
                .parseClaimsJws(token)
                .getBody();
        return claims.get("role", String.class);
    }
//    public String generateNewAccessToken(String refreshToken){
//        String email = extractUsername(refreshToken);
//        return generateAccessToken(
//                email,
//                extractRoleFromDatabase(email)
//        );
//    }
}

//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import org.springframework.stereotype.Service;
//
//import java.util.Date;
//
//@Service
//public class JwtService {
//    private static final String SECRET_KEY =
//            "mi_clave_super_secreta_para_desarrollo_123456";
//    public String generateToken(String email){
//        return Jwts.builder()
//                .setSubject(email)
//                .setIssuedAt(new Date())
//                .setExpiration(
//                        new Date(
//                                System.currentTimeMillis()
//                                            + 1000 * 60 * 60 * 24
//                        )
//                )
//                .signWith(
//                        SignatureAlgorithm.HS256,
//                        SECRET_KEY
//                )
//                .compact();
//    }
//}
