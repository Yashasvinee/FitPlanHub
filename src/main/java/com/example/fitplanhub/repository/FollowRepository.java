package com.example.fitplanhub.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fitplanhub.model.Follow;

public interface FollowRepository extends JpaRepository<Follow, Long> {
}
