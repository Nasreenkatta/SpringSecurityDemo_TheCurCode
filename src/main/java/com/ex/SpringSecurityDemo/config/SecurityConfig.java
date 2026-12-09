package com.ex.SpringSecurityDemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	 @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	 @Bean
	    public DaoAuthenticationProvider authenticationProvider(
	            UserDetailsService userDetailsService,
	            PasswordEncoder passwordEncoder) {

	        DaoAuthenticationProvider provider =
	                new DaoAuthenticationProvider(userDetailsService);

	        provider.setPasswordEncoder(passwordEncoder);

	        return provider;
	    }

	    // Authentication Manager
	    @Bean
	    public AuthenticationManager authenticationManager(
	            DaoAuthenticationProvider provider) {

	        return new ProviderManager(provider);
	    }

	    // Security Filter Chain
	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http)
	            throws Exception {

	        http
	           

	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/register", "/hello", "/csrf").permitAll()
	                .requestMatchers("/hi", "/hey").authenticated()
	                .anyRequest().authenticated()
	            )

	            .httpBasic(basic -> {});

	        return http.build();
	    }
	}
