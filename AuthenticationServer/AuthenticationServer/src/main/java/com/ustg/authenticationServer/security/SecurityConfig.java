package com.ustg.authenticationServer.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()  // disable CSRF for testing
            .authorizeHttpRequests()
                .requestMatchers("/api/foodnfun/**").permitAll()  // allow all requests to your APIs
                .anyRequest().authenticated() // secure other requests
            .and()
            .httpBasic(); // or .formLogin() if you want login form

        return http.build();
    }
}
