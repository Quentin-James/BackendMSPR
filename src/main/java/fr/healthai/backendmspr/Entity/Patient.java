package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "patients")
@Getter
@Setter
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer age;
    private String gender;
    @Column(name = "weight_kg")
    private BigDecimal weightKg;
    @Column(name = "height_cm")
    private BigDecimal heightCm;
    private BigDecimal bmi;

    // ← Ajouter ces deux relations
    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    private HealthProfile healthProfile;

    @OneToOne(mappedBy = "patient", cascade = CascadeType.ALL)
    private DietPreference dietPreference;
}