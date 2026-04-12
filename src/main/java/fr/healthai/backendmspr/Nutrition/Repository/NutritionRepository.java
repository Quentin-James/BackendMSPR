package fr.healthai.backendmspr.Nutrition.Repository;

import fr.healthai.backendmspr.Entity.NutritionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NutritionRepository extends JpaRepository<NutritionLog, Integer> {

    @Query("""
        SELECT n FROM NutritionLog n
        JOIN FETCH n.food f
        JOIN FETCH f.category c
        JOIN FETCH n.mealType m
    """)
    List<NutritionLog> findAllWithDetails();
}
