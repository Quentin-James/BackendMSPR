package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "nutrition_logs")
@Getter
@Setter
public class NutritionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "food_id", referencedColumnName = "id")
    private Food food;
    @ManyToOne
    @JoinColumn(name = "meal_type_id", referencedColumnName = "id")
    private MealType mealType;
    private BigDecimal calories;
    private BigDecimal protein;
    private BigDecimal carbohydrates;
    private BigDecimal fat;
    private BigDecimal fiber;
    private BigDecimal sugars;
    private BigDecimal sodium;
    private BigDecimal cholesterol;
    @Column(name = "water_intake")
    private Integer waterIntake;
    @Column(name = "created_at")
    private Timestamp createdAt;
}

