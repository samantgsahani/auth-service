package com.stech.auth_service.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.oauth2.jwt.Jwt;


@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Public OK";  
        // यह endpoint सबके लिए खुला है, कोई login नहीं चाहिए
    }

    @GetMapping("/secure")
    public String secureEndpoint(@AuthenticationPrincipal OidcUser user) {
        // @AuthenticationPrincipal OidcUser → login किए हुए user की जानकारी automatically inject हो जाएगी
        return "Secure OK for " + user.getPreferredUsername();  
        // secure endpoint पर user का username दिखेगा
    }

	/*
	 * @GetMapping("/token-info") public Map<String, Object>
	 * tokenInfo(@AuthenticationPrincipal Jwt jwt) { // @AuthenticationPrincipal Jwt
	 * → raw JWT claims access करने के लिए return jwt.getClaims(); // JWT के अंदर के
	 * सारे claims (iss, aud, exp, roles आदि) return करेगा }
	 */
    
    @GetMapping("/token-info")
    public Map<String, Object> tokenInfo(@AuthenticationPrincipal OidcUser user) {
        return user.getClaims();  // यह OIDC token के claims safely return करेगा
    }

    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal OidcUser user) {
        return user.getAttributes();  
        // OIDC user profile attributes (email, name, preferred_username आदि) return करेगा
    }
}