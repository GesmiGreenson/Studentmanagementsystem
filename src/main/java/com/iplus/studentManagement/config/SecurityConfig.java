package com.iplus.studentManagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // allow these without authentication
                .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()
                // everything else requires login
                .anyRequest().authenticated()
            )
            // disable CSRF for now (for testing; re-enable later if needed)
            .csrf(csrf -> csrf.disable())
            // disable Spring Security's default login page
            .formLogin(form -> form.disable());

        return http.build();
    }
}