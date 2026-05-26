package com.example.ecommerce_project.config;

import com.example.ecommerce_project.security.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;


import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

   private final JwtAuthFilter jwtAuthFilter;
    private final UserDetailsService customUserDetailsService;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter, UserDetailsService customUserDetailsService) {
        this.jwtAuthFilter = jwtAuthFilter;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager getAuthenticationManager(AuthenticationConfiguration config ) throws Exception{
        return config.getAuthenticationManager();

    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                .csrf(csrf->csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        ))
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/auth/register","/auth/login").permitAll()
                                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                                .requestMatchers(HttpMethod.GET, "/countries", "/countries/**").permitAll()
                                .requestMatchers(HttpMethod.POST, "/countries", "/countries/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/countries", "/countries/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/countries", "/countries/**").hasRole("ADMIN")

                                .requestMatchers(HttpMethod.GET, "/api/products", "/api/products/**").permitAll()
                                .requestMatchers("/api/products", "/api/products/**").hasAnyRole("MERCHANT", "ADMIN")

                                .requestMatchers(HttpMethod.POST, "/orders").authenticated()
                                .requestMatchers(HttpMethod.GET, "/orders/**").authenticated()

                                .requestMatchers(HttpMethod.GET, "/orders").hasAnyRole("MERCHANT", "ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/orders/*/status").hasAnyRole("MERCHANT", "ADMIN")

                                .requestMatchers("/order-items/**").hasAnyRole("MERCHANT", "ADMIN")

                                .requestMatchers(HttpMethod.GET,"/users").hasRole("ADMIN")
                                .requestMatchers("/users/**").authenticated()
                                
                                .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
