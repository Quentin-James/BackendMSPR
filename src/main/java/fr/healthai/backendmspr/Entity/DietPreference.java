package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "diet_preferences")
@Getter
@Setter
public class DietPreference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne
    @JoinColumn(name = "patient_id", referencedColumnName = "id")
    private Patient patient;
    @Column(name = "dietary_restrictions")
    private String dietaryRestrictions;
    private String allergies;
    @Column(name = "preferred_cuisine")
    private String preferredCuisine;
    @Column(name = "weekly_exercise_frequency")
    private Integer weeklyExerciseFrequency;
    @Column(name = "adherence_to_diet")
    private BigDecimal adherenceToDiet;
    // getters et setters
}

