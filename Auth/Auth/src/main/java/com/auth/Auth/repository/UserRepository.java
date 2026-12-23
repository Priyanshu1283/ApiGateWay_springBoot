package com.auth.Auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.auth.Auth.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Used during Register to check if email already exists
    boolean existsByEmail(String email);

    // Used during Login & Logout to fetch the user by email
    Optional<User> findByEmail(String email);
}