package fr.healthai.backendmspr.Nutrition;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NutritionDTO {
    private Integer id;
    private String foodName;
    private String categoryName;
    private String mealTypeName;
    private BigDecimal calories;
    private BigDecimal protein;
    private BigDecimal carbohydrates;
    private BigDecimal fat;
    private BigDecimal fiber;
    private BigDecimal sugars;
    private BigDecimal sodium;
    private BigDecimal cholesterol;
    private Integer waterIntake;
}