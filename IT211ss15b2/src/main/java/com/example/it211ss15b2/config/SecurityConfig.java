package com.example.it211ss15b2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http

                // REST API -> tắt CSRF
                .csrf(csrf -> csrf.disable())

                // tắt form login mặc định
                .formLogin(form -> form.disable())

                // cấu hình phân quyền
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/register",
                                "/api/auth/login"
                        ).permitAll()

                        .requestMatchers("/api/**")
                        .authenticated()

                        .anyRequest()
                        .permitAll()
                )

                // dùng Basic Auth để test
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}