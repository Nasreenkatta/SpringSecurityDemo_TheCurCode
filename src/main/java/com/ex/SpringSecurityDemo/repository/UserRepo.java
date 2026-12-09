package com.ex.SpringSecurityDemo.repository;

import org.springframework.stereotype.Repository;

import com.ex.SpringSecurityDemo.entity.User;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	Optional<User> findByUsername(String username);
}
