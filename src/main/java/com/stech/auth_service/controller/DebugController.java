package com.stech.auth_service.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DebugController {

    @GetMapping("/debug")
    public Map<String, Object> debug(@AuthenticationPrincipal OAuth2User principal) {
        return principal.getAttributes(); // shows all claims from Keycloak token
    }
}
