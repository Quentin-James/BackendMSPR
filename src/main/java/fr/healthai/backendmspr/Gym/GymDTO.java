package fr.healthai.backendmspr.Gym;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GymDTO {

    // Patient
    private Integer patientId;
    private Integer age;
    private String gender;
    private BigDecimal weightKg;
    private BigDecimal heightCm;
    private BigDecimal bmi;

    // FitnessSession
    private Integer sessionId;
    private Integer maxBpm;
    private Integer avgBpm;
    private Integer restingBpm;
    private BigDecimal sessionDurationHours;
    private BigDecimal caloriesBurned;
    private String workoutType;
    private BigDecimal fatPercentage;
    private BigDecimal waterIntakeLiters;
    private Integer workoutFrequencyDaysWeek;
    private Integer experienceLevel;
}