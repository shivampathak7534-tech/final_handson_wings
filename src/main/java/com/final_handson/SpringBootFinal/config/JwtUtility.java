package com.final_handson.SpringBootFinal.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtility {
    @Value("${jwt.secretKey}")
    private String secretKey;

    @Value("${jwt.token.validity}")
    private Long tokenValidity;

    private SecretKey getKey(){
        byte[] bytesArr = Decoders.BASE64.decode(secretKey);
        if(bytesArr.length<32){
            throw new IllegalArgumentException("Key size must be greater than 32");
        }
        return Keys.hmacShaKeyFor(bytesArr);
    }

    //generate key
    public String generateKey(String username){
        return Jwts.builder().setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+ tokenValidity))
                .signWith(getKey() , SignatureAlgorithm.HS256).compact();
    }

    //extraSubject
    //extraExpiration
    //extraAllClaim
    //getuser
    //validateToken

    public Claims extractAllClaims(final String token){
        return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJwt(token).getBody();
    }

    public String extraSubject(final String token){
        Claims claims = extractAllClaims(token);
        String username = claims.getSubject();
        return username;
    }

    public Date extractExpiration(final String token){
        Claims claims = extractAllClaims(token);
        Date expiration = claims.getExpiration();
        return expiration;
    }

    @Autowired
    UserDetailsService userDetailsService;

    //get User name from token
    public UserDetails getUser(final String token){
        String username = extraSubject(token);
        return userDetailsService.loadUserByUsername(username);
    }

    //validate token
    public boolean validateToken(final String token , UserDetails userDetails){
        String subject = extraSubject(token);
        if(userDetails.getUsername() != subject && userDetails.getUsername().trim().isEmpty() && subject.trim().isEmpty()){
//            throw new CustomException();
            throw new RuntimeException("Invalid Token");
        }else{
            Date date = extractExpiration(token);
            if(date.before(new Date())){
                return true;
            }else{
                return false;
            }
        }
    }
}
