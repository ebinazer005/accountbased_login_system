package com.example.demo.jwt;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class Jwtutill {
	
	private static final String SECRET_KEY_STRING = "nrdgXv8RqRnJXGtPWTQu1OpvUCgeUpMCRyh03b7H2Ml";
	
	private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
	
	public String generateToken(UserDetails userDetails) {
		
		return Jwts.builder()
				.subject(userDetails.getUsername())
				.claim("role", userDetails.getAuthorities().toString()) 
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(SECRET_KEY,Jwts.SIG.HS256)
				.compact();
				
	}
	
	public boolean ValidateToken(String token, UserDetails userDetails) {
		return ExstractUserEmail(token).equals(userDetails.getUsername());
		}
	
	public String ExstractUserEmail(String token) {
		return Jwts.parser()
		.verifyWith(SECRET_KEY)
		.build()
		.parseSignedClaims(token)
		.getPayload()
		.getSubject();
		}
	}
	


