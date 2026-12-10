package com.ex.SpringSecurityDemo.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	 private final SecretKey key = Keys.hmacShaKeyFor(
		        java.util.Base64.getDecoder().decode(
		            "MDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDE="
		        )
		    );

		    public String generateToken(String username) {

		        return Jwts.builder()
		                .subject(username)
		                .issuedAt(new Date())
		                .expiration(new Date(
		                    System.currentTimeMillis() + 1000 * 60 * 30
		                ))
		                .signWith(key)
		                .compact();
		    }

		    public String extractUsername(String token) {

		        return Jwts.parser()
		                .verifyWith(key)
		                .build()
		                .parseSignedClaims(token)
		                .getPayload()
		                .getSubject();
		    }
		}

