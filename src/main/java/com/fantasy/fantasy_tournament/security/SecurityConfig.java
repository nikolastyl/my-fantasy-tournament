package com.fantasy.fantasy_tournament.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/*
 * Temporary security configuration.
 *
 * Authentication and JWT will be added later.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(
                        auth -> auth
                                .anyRequest()
                                .permitAll()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}