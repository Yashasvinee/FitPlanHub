// package com.example.fitplanhub.controller;

// import java.util.List;
// import java.util.Optional;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.fitplanhub.model.FitnessPlan;
// import com.example.fitplanhub.model.User;
// import com.example.fitplanhub.repository.FitnessPlanRepository;
// import com.example.fitplanhub.repository.UserRepository;

// @RestController
// @RequestMapping("/plans")
// public class PlanController {

//     @Autowired
//     private FitnessPlanRepository planRepository;

//     @Autowired
//     private UserRepository userRepository;

//     // ===== CREATE PLAN =====
//     @PostMapping("/create/{trainerId}")
//     public String createPlan(@PathVariable Long trainerId, @RequestBody FitnessPlan plan) {
//         Optional<User> trainer = userRepository.findById(trainerId);
//         if (trainer.isPresent() && trainer.get().getRole().equals("TRAINER")) {
//             // plan.setTrainer(trainer.get());
//             planRepository.save(plan);
//             return "Plan created successfully";
//         }
//         return "Trainer not found or invalid role";
//     }

//     // ===== LIST ALL PLANS =====
//     @GetMapping("/all")
//     public List<FitnessPlan> getAllPlans() {
//         return planRepository.findAll();
//     }

//     // ===== LIST PLANS BY TRAINER =====
//     // @GetMapping("/trainer/{trainerId}")
//     // public List<FitnessPlan> getTrainerPlans(@PathVariable Long trainerId) {
//     //     // return planRepository.findByTrainerId(trainerId);
//     // }
// }

// package com.example.fitplanhub.controller;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import com.example.fitplanhub.model.FitnessPlan;
// import com.example.fitplanhub.repository.FitnessPlanRepository;

// @RestController
// @RequestMapping("/plans")
// public class PlanController {

//     @Autowired
//     private FitnessPlanRepository planRepository;

//     // Create fitness plan (Trainer)
//     @PostMapping("/create")
//     public FitnessPlan createPlan(@RequestBody FitnessPlan plan) {
//         return planRepository.save(plan);
//     }

//     // Get all plans (User dashboard)
//     @GetMapping("/all")
//     public List<FitnessPlan> getAllPlans() {
//         return planRepository.findAll();
//     }
// }

package com.example.fitplanhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.fitplanhub.model.FitnessPlan;
import com.example.fitplanhub.repository.FitnessPlanRepository;

@RestController
@RequestMapping("/plans")
public class PlanController {

    @Autowired
    private FitnessPlanRepository planRepository;

    @PostMapping("/create")
    public FitnessPlan createPlan(@RequestBody FitnessPlan plan) {
        return planRepository.save(plan);
    }

    @GetMapping("/all")
    public List<FitnessPlan> getAllPlans() {
        return planRepository.findAll();
    }
}
