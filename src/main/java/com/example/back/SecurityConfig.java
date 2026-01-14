package com.example.back;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // désactive la protection CSRF pour simplifier
            .authorizeHttpRequests()
                .anyRequest().permitAll(); // autorise toutes les requêtes sans login
        return http.build();
    }
}
