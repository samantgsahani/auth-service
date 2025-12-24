package com.stech.auth_service.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@GetMapping("/me")
    public Map<String, Object> getUserInfo(@AuthenticationPrincipal OAuth2User principal) {
        return principal.getAttributes(); // Shows Keycloak claims
    }
	
	
	@GetMapping("/token")
    public String getToken(@AuthenticationPrincipal OidcUser oidcUser) {
        // Print the ID token string
        String idToken = oidcUser.getIdToken().getTokenValue();
        System.out.println("ID Token: " + idToken);
        return idToken;
    }
	
	
	
}
