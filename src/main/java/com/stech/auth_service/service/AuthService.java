package com.stech.auth_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stech.auth_service.model.Role;
import com.stech.auth_service.model.User;
import com.stech.auth_service.repository.UserRepository;

@Service
public class AuthService {
	/*
	 * @Autowired private UserRepository userRepository;
	 * 
	 * @Autowired private JwtService jwtService;
	 * 
	 * public String login(String username, String password) { User user =
	 * userRepository.findByUsername(username).orElseThrow(() -> new
	 * RuntimeException("User not found"));
	 * 
	 * if (!user.getPassword().equals(password)) { throw new
	 * RuntimeException("Invalid password"); }
	 * 
	 * List<String> roles =
	 * user.getRoles().stream().map(Role::getName).collect(Collectors.toList());
	 * return jwtService.generateToken(username, roles); }
	 */
}
