package com.stech.auth_service.dto;

public class LoginResponse {
	private String token;

	public LoginResponse(String token) {
		this.token = token;
	}

	public String getToken() {
		return token;
	}

	@Override
	public String toString() {
		return "LoginResponse [token=" + token + "]";
	}

	
	
}
