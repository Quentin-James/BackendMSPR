package fr.healthai.backendmspr.mapping;

import jakarta.persistence.*;

@Entity
@Table(name = "meal_types")
public class MealType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    // getters et setters
}

