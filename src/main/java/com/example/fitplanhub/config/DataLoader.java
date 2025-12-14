package com.example.fitplanhub.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.fitplanhub.model.FitnessPlan;
import com.example.fitplanhub.repository.FitnessPlanRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DataLoader {

    @Autowired
    private FitnessPlanRepository repository;

    @PostConstruct
    public void loadData() {
        if (repository.count() == 0) {
            FitnessPlan plan = new FitnessPlan();
            plan.setTitle("Fat Loss Beginner Plan");
            plan.setDescription("30 day beginner friendly fat loss program");
            plan.setPrice(999);
            plan.setDuration("30 days");
            plan.setTrainerId(1L);
            plan.setTrainerName("Demo Trainer");

            repository.save(plan);
        }
    }
}
