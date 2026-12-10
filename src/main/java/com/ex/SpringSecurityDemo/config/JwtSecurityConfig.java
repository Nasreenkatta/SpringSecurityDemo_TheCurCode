
package com.ex.SpringSecurityDemo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class JwtSecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Bean
    @Order(1)
    public SecurityFilterChain jwtFilterChain(
            HttpSecurity http) throws Exception {

        http
            .securityMatcher("/jwt/**")  //matchers should go through jwt validation

            .csrf(csrf -> csrf.disable())  ////

            .sessionManagement(session ->
                session.sessionCreationPolicy(   //// making this as statelss not to create any http session
                    SessionCreationPolicy.STATELESS
                )
            )

            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/jwt/login").permitAll()
                .anyRequest().authenticated()      // since user logins first time so no jwt 
            )

            .addFilterBefore(
                jwtAuthFilter,
                UsernamePasswordAuthenticationFilter.class
            );    // goes to filtere class to perform main steps

        return http.build();
    }
}
//This class tells the which urls should be authentiates via jwt and basic http authentication public etc
