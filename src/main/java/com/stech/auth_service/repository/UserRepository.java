package com.stech.auth_service.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.stech.auth_service.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

