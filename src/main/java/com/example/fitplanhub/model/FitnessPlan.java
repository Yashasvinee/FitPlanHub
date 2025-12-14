// package com.example.fitplanhub.model;


// import jakarta.persistence.Column;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity
// public class FitnessPlan {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(nullable = false)
//     private String title;

//     @Column(length = 1000)
//     private String description;

//     private double price;

//     private String duration; // e.g. 30 days

//     @ManyToOne
//     @JoinColumn(name = "trainer_id", nullable = false)
//     private User trainer;

//     // ===== Getters & Setters =====

//     public Long getId() {
//         return id;
//     }

//     public void setId(Long id) {
//         this.id = id;
//     }

//     public String getTitle() {
//         return title;
//     }

//     public void setTitle(String title) {
//         this.title = title;
//     }

//     public String getDescription() {
//         return description;
//     }
 
//     public void setDescription(String description) {
//         this.description = description;
//     }
 
//     public double getPrice() {
//         return price;
//     }
 
//     public void setPrice(double price) {
//         this.price = price;
//     }
 
//     public String getDuration() {
//         return duration;
//     }
 
//     public void setDuration(String duration) {
//         this.duration = duration;
//     }
 
//     public User getTrainer() {
//         return trainer;
//     }
 
//     public void setTrainer(User trainer) {
//         this.trainer = trainer;
//     }
// }
package com.example.fitplanhub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FitnessPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private double price;
    private String duration;

    private Long trainerId;
    private String trainerName;

    // ===== Getters and Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
 
    public void setTitle(String title) {
        this.title = title;
    }
 
    public String getDescription() {
        return description;
    }
 
    public void setDescription(String description) {
        this.description = description;
    }
 
    public double getPrice() {
        return price;
    }
 
    public void setPrice(double price) {
        this.price = price;
    }
 
    public String getDuration() {
        return duration;
    }
 
    public void setDuration(String duration) {
        this.duration = duration;
    }
 
    public Long getTrainerId() {
        return trainerId;
    }
 
    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
    }
 
    public String getTrainerName() {
        return trainerName;
    }
 
    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }
}
