package fr.healthai.backendmspr.Diet;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DietDTO {

    // Patient
    private Integer patientId;
    private Integer age;
    private String gender;
    private BigDecimal weightKg;
    private BigDecimal heightCm;
    private BigDecimal bmi;

    // HealthProfile
    private String diseaseType;
    private String severity;
    private String physicalActivityLevel;
    private Integer dailyCaloricIntake;
    private BigDecimal cholesterolMgDl;
    private Integer bloodPressureMmhg;
    private BigDecimal glucoseMgDl;

    // DietPreference
    private String dietaryRestrictions;
    private String allergies;
    private String preferredCuisine;
    private Integer weeklyExerciseFrequency;
    private BigDecimal adherenceToDiet;
}
