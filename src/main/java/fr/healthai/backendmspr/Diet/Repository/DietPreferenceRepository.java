package fr.healthai.backendmspr.Diet.Repository;

import fr.healthai.backendmspr.Entity.DietPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DietPreferenceRepository extends JpaRepository<DietPreference, Integer> {
}
