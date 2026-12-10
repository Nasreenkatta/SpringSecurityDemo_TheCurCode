package com.ex.SpringSecurityDemo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ex.SpringSecurityDemo.entity.JwtLoginRequest;
import com.ex.SpringSecurityDemo.entity.User;
import com.ex.SpringSecurityDemo.service.JwtService;
import com.ex.SpringSecurityDemo.service.MyUserDetailsService;

import jakarta.servlet.http.HttpServletRequest;
@RestController
public class UserController {
	  @Autowired
	    private MyUserDetailsService userService;

	    @PostMapping("/register")
	    public String register(@RequestBody User user) {
	        return userService.register(user);
	    }

	    @GetMapping("/hello")
	    public String hello() {
	        return "Hello API - Public access";
	    }

	    @GetMapping("/hi")
	    public String hi() {
	        return "Hi API - Authenticated";
	    }

	    @GetMapping("/hey")
	    public String hey() {
	        return "Hey API - Authenticated";
	    }
	    @GetMapping("/csrf")
	    public CsrfToken getcsrf(HttpServletRequest request) {
	    	return (CsrfToken) request.getAttribute(CsrfToken.class.getName());
	    }
	    
	    @Autowired
	    private AuthenticationManager authenticationManager;

	    @Autowired
	    private JwtService jwtService;

@PostMapping("/jwt/login")
public Map<String, String> login(@RequestBody JwtLoginRequest request) {

    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(
            request.getUsername(),
            request.getPassword()
        )
    );

    String token = jwtService.generateToken(request.getUsername());

    return Map.of("token", token);
}

@GetMapping("/jwt/hello")
public String jwtHello() {

    return "Hello! JWT authentication successful";
}

	}

