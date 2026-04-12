package fr.healthai.backendmspr.Gym.Repository;

import fr.healthai.backendmspr.Entity.FitnessSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GymRepository extends JpaRepository<FitnessSession, Integer> {

    @Query("""
        SELECT fs FROM FitnessSession fs
        JOIN FETCH fs.patient p
    """)
    List<FitnessSession> findAllWithDetails();
}