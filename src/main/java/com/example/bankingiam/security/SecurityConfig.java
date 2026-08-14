package com.example.bankingiam.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                        "/actuator/health")
                    .permitAll()

                .requestMatchers(
                        HttpMethod.POST,
                        "/api/v1/auth/register")
                    .permitAll()

                .anyRequest()
                    .authenticated()
            )

            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}