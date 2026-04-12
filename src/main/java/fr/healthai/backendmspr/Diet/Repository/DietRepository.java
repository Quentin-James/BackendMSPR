package fr.healthai.backendmspr.Diet.Repository;

import fr.healthai.backendmspr.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DietRepository extends JpaRepository<Patient, Integer> {

    @Query("""
        SELECT p FROM Patient p
        JOIN FETCH p.healthProfile hp
        JOIN FETCH p.dietPreference dp
    """)
    List<Patient> findAllWithDetails();
}
