package fr.healthai.backendmspr.Nutrition.Repository;

import fr.healthai.backendmspr.Entity.MealType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MealTypeRepository extends JpaRepository<MealType, Integer> {
    Optional<MealType> findByName(String name);
}