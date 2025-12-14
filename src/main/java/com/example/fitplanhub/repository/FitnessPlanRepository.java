// package com.example.fitplanhub.repository;


// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;

// import com.example.fitplanhub.model.FitnessPlan;

// public interface FitnessPlanRepository extends JpaRepository<FitnessPlan, Long> {

//     List<FitnessPlan> findByTrainerId(Long trainerId);
// }
package com.example.fitplanhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.fitplanhub.model.FitnessPlan;

public interface FitnessPlanRepository extends JpaRepository<FitnessPlan, Long> {
}
