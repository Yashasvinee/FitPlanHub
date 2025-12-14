package com.example.fitplanhub.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fitplanhub.model.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    List<Subscription> findByUserId(Long userId);
}

