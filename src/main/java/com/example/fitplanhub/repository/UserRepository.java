package com.example.fitplanhub.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fitplanhub.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
