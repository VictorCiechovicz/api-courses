package com.rocket.apicourses.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // desabilita CSRF (recomendado para APIs REST)
                .authorizeHttpRequests(auth -> auth
                        // 🔓 Rotas públicas
                        .requestMatchers("/api-courses/get", "/api-courses/get/**").permitAll()
                        .requestMatchers("/api-courses/create", "/api-courses/edit", "/api-courses/delete/**").permitAll()
                        // 🔒 Caso queira bloquear outras rotas no futuro
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}