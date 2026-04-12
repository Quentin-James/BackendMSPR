package fr.healthai.backendmspr.Gym;

import fr.healthai.backendmspr.Entity.FitnessSession;
import fr.healthai.backendmspr.Entity.Patient;
import fr.healthai.backendmspr.Gym.Repository.GymRepository;
import fr.healthai.backendmspr.Gym.Repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GymService {

    private final GymRepository gymRepository;
    private final PatientRepository patientRepository;

    // GET all
    public List<GymDTO> getAll() {
        return gymRepository.findAllWithDetails()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // GET by id
    public GymDTO getById(Integer id) {
        FitnessSession session = gymRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FitnessSession introuvable : " + id));
        return toDTO(session);
    }

    // POST
    public GymDTO create(GymDTO dto) {
        Patient patient = new Patient();
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setWeightKg(dto.getWeightKg());
        patient.setHeightCm(dto.getHeightCm());
        patient.setBmi(dto.getBmi());
        Patient savedPatient = patientRepository.save(patient);

        FitnessSession session = toEntity(dto, savedPatient);
        return toDTO(gymRepository.save(session));
    }

    // PUT
    public GymDTO update(Integer id, GymDTO dto) {
        FitnessSession session = gymRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FitnessSession introuvable : " + id));

        Patient patient = session.getPatient();
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setWeightKg(dto.getWeightKg());
        patient.setHeightCm(dto.getHeightCm());
        patient.setBmi(dto.getBmi());
        patientRepository.save(patient);

        session.setMaxBpm(dto.getMaxBpm());
        session.setAvgBpm(dto.getAvgBpm());
        session.setRestingBpm(dto.getRestingBpm());
        session.setSessionDurationHours(dto.getSessionDurationHours());
        session.setCaloriesBurned(dto.getCaloriesBurned());
        session.setWorkoutType(dto.getWorkoutType());
        session.setFatPercentage(dto.getFatPercentage());
        session.setWaterIntakeLiters(dto.getWaterIntakeLiters());
        session.setWorkoutFrequencyDaysWeek(dto.getWorkoutFrequencyDaysWeek());
        session.setExperienceLevel(dto.getExperienceLevel());

        return toDTO(gymRepository.save(session));
    }

    // DELETE
    public void delete(Integer id) {
        gymRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FitnessSession introuvable : " + id));
        gymRepository.deleteById(id);
    }

    // --- Utilitaire NaN ---
    private BigDecimal cleanDecimal(BigDecimal value) {
        if (value == null) return null;
        if (value.toString().equalsIgnoreCase("NaN")) return null;
        return value;
    }

    // --- Mapper entity -> DTO ---
    private GymDTO toDTO(FitnessSession fs) {
        GymDTO dto = new GymDTO();

        // Patient
        dto.setPatientId(fs.getPatient().getId());
        dto.setAge(fs.getPatient().getAge());
        dto.setGender(fs.getPatient().getGender());
        dto.setWeightKg(cleanDecimal(fs.getPatient().getWeightKg()));
        dto.setHeightCm(cleanDecimal(fs.getPatient().getHeightCm()));
        dto.setBmi(cleanDecimal(fs.getPatient().getBmi()));

        // FitnessSession
        dto.setSessionId(fs.getId());
        dto.setMaxBpm(fs.getMaxBpm());
        dto.setAvgBpm(fs.getAvgBpm());
        dto.setRestingBpm(fs.getRestingBpm());
        dto.setSessionDurationHours(cleanDecimal(fs.getSessionDurationHours()));
        dto.setCaloriesBurned(cleanDecimal(fs.getCaloriesBurned()));
        dto.setWorkoutType(fs.getWorkoutType());
        dto.setFatPercentage(cleanDecimal(fs.getFatPercentage()));
        dto.setWaterIntakeLiters(cleanDecimal(fs.getWaterIntakeLiters()));
        dto.setWorkoutFrequencyDaysWeek(fs.getWorkoutFrequencyDaysWeek());
        dto.setExperienceLevel(fs.getExperienceLevel());

        return dto;
    }

    // --- Mapper DTO -> entity ---
    private FitnessSession toEntity(GymDTO dto, Patient patient) {
        FitnessSession session = new FitnessSession();
        session.setPatient(patient);
        session.setMaxBpm(dto.getMaxBpm());
        session.setAvgBpm(dto.getAvgBpm());
        session.setRestingBpm(dto.getRestingBpm());
        session.setSessionDurationHours(dto.getSessionDurationHours());
        session.setCaloriesBurned(dto.getCaloriesBurned());
        session.setWorkoutType(dto.getWorkoutType());
        session.setFatPercentage(dto.getFatPercentage());
        session.setWaterIntakeLiters(dto.getWaterIntakeLiters());
        session.setWorkoutFrequencyDaysWeek(dto.getWorkoutFrequencyDaysWeek());
        session.setExperienceLevel(dto.getExperienceLevel());
        return session;
    }
}
