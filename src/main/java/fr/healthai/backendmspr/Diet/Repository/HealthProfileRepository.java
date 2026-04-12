package fr.healthai.backendmspr.Diet.Repository;

import fr.healthai.backendmspr.Entity.HealthProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HealthProfileRepository extends JpaRepository<HealthProfile, Integer> {
}