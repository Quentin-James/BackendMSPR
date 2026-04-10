package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "health_profiles")
@Getter
@Setter
public class HealthProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne
    @JoinColumn(name = "patient_id", referencedColumnName = "id")
    private Patient patient;
    @Column(name = "disease_type")
    private String diseaseType;
    private String severity;
    @Column(name = "physical_activity_level")
    private String physicalActivityLevel;
    @Column(name = "daily_caloric_intake")
    private Integer dailyCaloricIntake;
    @Column(name = "cholesterol_mg_dl")
    private BigDecimal cholesterolMgDl;
    @Column(name = "blood_pressure_mmhg")
    private Integer bloodPressureMmhg;
    @Column(name = "glucose_mg_dl")
    private BigDecimal glucoseMgDl;
    // getters et setters
}

