package com.ex.SpringSecurityDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ex.SpringSecurityDemo.entity.User;
import com.ex.SpringSecurityDemo.repository.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {
	  @Autowired
	    private UserRepo userRepo;

	    @Autowired
	    private PasswordEncoder passwordEncoder;


	    // Registration logic
	    public String register(User user) {

	        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
	            return "Username already exists";
	        }

	        user.setPassword(passwordEncoder.encode(user.getPassword()));

	        userRepo.save(user);

	        return "User registered successfully";
	    }


	    // Spring Security authentication logic
	    @Override
	    public UserDetails loadUserByUsername(String username)
	            throws UsernameNotFoundException {

	        User user = userRepo.findByUsername(username)
	                .orElseThrow(() ->
	                    new UsernameNotFoundException("User not found"));

	        return org.springframework.security.core.userdetails.User
	                .withUsername(user.getUsername())
	                .password(user.getPassword())
	                .roles("USER")
	                .build();
	    }
	}
	

