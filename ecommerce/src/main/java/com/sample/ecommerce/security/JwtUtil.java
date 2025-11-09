package com.sample.ecommerce.security;

import java.security.Key;
import java.util.Date;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

   
// Jwtutil is used to generate and validate token
@Service
public class JwtUtil {
     
	
	
	private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
	

	public String generateToken(String userName) {
		
		 long now = System.currentTimeMillis();
		 long duration = 1000*60*10;
		 
		 return Jwts.builder()
				 .setSubject(userName)
				 .setIssuedAt(new Date(now))
				 .setExpiration(new Date(now + duration))
				 .signWith(key)
				 .compact();
	}
	
	public Jws<Claims> validateToken(String token){
		
		 try {
		        return Jwts.parserBuilder()
		                .setSigningKey(key)        
		                .build()
		                .parseClaimsJws(token);    
		    } catch (Exception e) {
		        throw new RuntimeException("Invalid or expired JWT token", e);
		    }
	}
	
	
	
	
	   
}
