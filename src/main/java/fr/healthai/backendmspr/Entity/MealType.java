package fr.healthai.backendmspr.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "meal_types")
public class MealType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    // getters et setters
}

