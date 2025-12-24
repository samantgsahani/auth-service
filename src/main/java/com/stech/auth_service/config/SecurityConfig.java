package com.stech.auth_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

/*
 * @Configuration
 * 
 * @EnableWebSecurity public class SecurityConfig {
 * 
 * @Bean public SecurityFilterChain securityFilterChain(HttpSecurity http)
 * throws Exception { http .csrf(csrf -> csrf.disable())
 * .authorizeHttpRequests(auth -> auth
 * .requestMatchers("/public/**").permitAll() .anyRequest().authenticated() )
 * .oauth2Login(Customizer.withDefaults()); // Login with Keycloak return
 * http.build(); } }
 */


@Configuration                  // यह बताता है कि यह class configuration purpose के लिए है
@EnableWebSecurity              // Spring Security enable करता है
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public", "/actuator/health").permitAll()  
                // "/api/public" और "/actuator/health" endpoints सबके लिए खुले रहेंगे (कोई login नहीं चाहिए)
                .anyRequest().authenticated()  
                // बाकी सारे endpoints के लिए authentication ज़रूरी होगा
            )
            .oauth2Login()   // OAuth2/OpenID Connect login flow enable करता है (Keycloak से login होगा)
            .and()
            .logout(logout -> logout
                .logoutUrl("/logout")  
                // जब user "/logout" hit करेगा तो logout process शुरू होगा
                .logoutSuccessHandler((request, response, authentication) -> {
                    String postLogoutRedirect = "http://localhost:8081/";  
                    // logout के बाद user को redirect करने का URL
                    String logoutUrl = "http://localhost:7070/realms/practice-realm/protocol/openid-connect/logout"
                            + "?post_logout_redirect_uri=" + postLogoutRedirect;  
                    // Keycloak का logout endpoint + redirect URI
                    response.sendRedirect(logoutUrl);  
                    // logout के बाद user को Keycloak logout URL पर भेज दिया जाएगा
                })
            );

        http.csrf(csrf -> csrf.disable());  
        // CSRF protection disable कर दिया (REST APIs में ज़रूरी नहीं होता, forms में होता है)

        return http.build();  
        // SecurityFilterChain object return करता है जो Spring Security को बताता है कि rules कैसे apply करने हैं
    }
}