package com.stech.auth_service.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;



@Service
public class JwtService {
	/*
	 * @Value("${jwt.secret}") private String secret;
	 * 
	 * @Value("${jwt.expiration}") private long expiration;
	 * 
	 * public String generateToken(String username, List<String> roles) { return
	 * Jwts.builder() .setSubject(username) .claim("roles", roles) .setIssuedAt(new
	 * Date()) .setExpiration(new Date(System.currentTimeMillis() + expiration))
	 * .signWith(SignatureAlgorithm.HS256, secret) .compact(); }
	 */
}

