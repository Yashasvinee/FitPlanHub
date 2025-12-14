package com.example.fitplanhub.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fitplanhub.model.FitnessPlan;
import com.example.fitplanhub.model.Subscription;
import com.example.fitplanhub.model.User;
import com.example.fitplanhub.repository.FitnessPlanRepository;
import com.example.fitplanhub.repository.SubscriptionRepository;
import com.example.fitplanhub.repository.UserRepository;

@RestController
@RequestMapping("/subscribe")
public class SubscriptionController {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FitnessPlanRepository planRepository;

    @PostMapping("/{userId}/{planId}")
    public String subscribe(@PathVariable Long userId, @PathVariable Long planId) {
        Optional<User> user = userRepository.findById(userId);
        Optional<FitnessPlan> plan = planRepository.findById(planId);

        if (user.isPresent() && plan.isPresent()) {
            Subscription subscription = new Subscription();
            subscription.setUser(user.get());
            subscription.setPlan(plan.get());
            subscriptionRepository.save(subscription);
            return "Subscription successful";
        }
        return "User or Plan not found";
    }
}
