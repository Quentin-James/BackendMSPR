package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "patients")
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
    // getters et setters
}

