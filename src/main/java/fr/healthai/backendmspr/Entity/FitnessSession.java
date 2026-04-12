package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "fitness_sessions")
@Getter
@Setter
public class FitnessSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "patient_id", referencedColumnName = "id")
    private Patient patient;
    @Column(name = "max_bpm")
    private Integer maxBpm;
    @Column(name = "avg_bpm")
    private Integer avgBpm;
    @Column(name = "resting_bpm")
    private Integer restingBpm;
    @Column(name = "session_duration_hours")
    private BigDecimal sessionDurationHours;
    @Column(name = "calories_burned")
    private BigDecimal caloriesBurned;
    @Column(name = "workout_type")
    private String workoutType;
    @Column(name = "fat_percentage")
    private BigDecimal fatPercentage;
    @Column(name = "water_intake_liters")
    private BigDecimal waterIntakeLiters;
    @Column(name = "workout_frequency_days_week")
    private Integer workoutFrequencyDaysWeek;
    @Column(name = "experience_level")
    private Integer experienceLevel;
    // getters et setters
}

