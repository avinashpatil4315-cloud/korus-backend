package com.korus.ems.config;

import com.korus.ems.security.JwtAuthenticationFilter;
import com.korus.ems.security.JwtAuthenticationEntryPoint;
import com.korus.ems.security.CustomAccessDeniedHandler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    // 🔥 Inject JWT Filter
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    // 🔥 Inject Custom 401 Handler
    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    // 🔥 Inject Custom 403 Handler
    @Autowired
    private CustomAccessDeniedHandler customAccessDeniedHandler;

    // 🔐 Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 🔐 Security Configuration
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // ❌ Disable CSRF (API based app)
                .csrf(csrf -> csrf.disable())

                // ❌ Make session stateless (JWT system)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // 🔐 Authorization Rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll() // Public APIs
                        .anyRequest().authenticated()                // Secure all others
                )

                // 🔥 Custom Exception Handling (IMPORTANT)
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(customAccessDeniedHandler)
                )

                // ❌ Disable default login form
                .formLogin(form -> form.disable())

                // ❌ Disable HTTP Basic
                .httpBasic(basic -> basic.disable());

        // 🔥 Add JWT Filter before Spring Authentication Filter
        http.addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }
}