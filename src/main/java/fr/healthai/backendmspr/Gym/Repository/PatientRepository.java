package fr.healthai.backendmspr.Gym.Repository;

import fr.healthai.backendmspr.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
}
