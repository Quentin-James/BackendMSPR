package fr.healthai.backendmspr.Diet;

import fr.healthai.backendmspr.Diet.Repository.DietPreferenceRepository;
import fr.healthai.backendmspr.Diet.Repository.DietRepository;
import fr.healthai.backendmspr.Diet.Repository.HealthProfileRepository;
import fr.healthai.backendmspr.Entity.DietPreference;
import fr.healthai.backendmspr.Entity.HealthProfile;
import fr.healthai.backendmspr.Entity.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DietService {

    private final DietRepository dietRepository;
    private final HealthProfileRepository healthProfileRepository;
    private final DietPreferenceRepository dietPreferenceRepository;

    // GET all
    public List<DietDTO> getAll() {
        return dietRepository.findAllWithDetails()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // GET by id
    public DietDTO getById(Integer id) {
        Patient patient = dietRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable : " + id));
        return toDTO(patient);
    }

    // POST
    public DietDTO create(DietDTO dto) {
        Patient patient = new Patient();
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setWeightKg(dto.getWeightKg());
        patient.setHeightCm(dto.getHeightCm());
        patient.setBmi(dto.getBmi());
        Patient savedPatient = dietRepository.save(patient);

        HealthProfile hp = new HealthProfile();
        hp.setPatient(savedPatient);
        hp.setDiseaseType(dto.getDiseaseType());
        hp.setSeverity(dto.getSeverity());
        hp.setPhysicalActivityLevel(dto.getPhysicalActivityLevel());
        hp.setDailyCaloricIntake(dto.getDailyCaloricIntake());
        hp.setCholesterolMgDl(dto.getCholesterolMgDl());
        hp.setBloodPressureMmhg(dto.getBloodPressureMmhg());
        hp.setGlucoseMgDl(dto.getGlucoseMgDl());
        healthProfileRepository.save(hp);

        DietPreference dp = new DietPreference();
        dp.setPatient(savedPatient);
        dp.setDietaryRestrictions(dto.getDietaryRestrictions());
        dp.setAllergies(dto.getAllergies());
        dp.setPreferredCuisine(dto.getPreferredCuisine());
        dp.setWeeklyExerciseFrequency(dto.getWeeklyExerciseFrequency());
        dp.setAdherenceToDiet(dto.getAdherenceToDiet());
        dietPreferenceRepository.save(dp);

        return getById(savedPatient.getId());
    }

    // PUT
    public DietDTO update(Integer id, DietDTO dto) {
        Patient patient = dietRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable : " + id));

        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setWeightKg(dto.getWeightKg());
        patient.setHeightCm(dto.getHeightCm());
        patient.setBmi(dto.getBmi());
        dietRepository.save(patient);

        HealthProfile hp = patient.getHealthProfile();
        hp.setDiseaseType(dto.getDiseaseType());
        hp.setSeverity(dto.getSeverity());
        hp.setPhysicalActivityLevel(dto.getPhysicalActivityLevel());
        hp.setDailyCaloricIntake(dto.getDailyCaloricIntake());
        hp.setCholesterolMgDl(dto.getCholesterolMgDl());
        hp.setBloodPressureMmhg(dto.getBloodPressureMmhg());
        hp.setGlucoseMgDl(dto.getGlucoseMgDl());
        healthProfileRepository.save(hp);

        DietPreference dp = patient.getDietPreference();
        dp.setDietaryRestrictions(dto.getDietaryRestrictions());
        dp.setAllergies(dto.getAllergies());
        dp.setPreferredCuisine(dto.getPreferredCuisine());
        dp.setWeeklyExerciseFrequency(dto.getWeeklyExerciseFrequency());
        dp.setAdherenceToDiet(dto.getAdherenceToDiet());
        dietPreferenceRepository.save(dp);

        return getById(id);
    }

    // DELETE
    public void delete(Integer id) {
        dietRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable : " + id));
        dietRepository.deleteById(id);
    }

    // --- Utilitaire NaN ---
    private BigDecimal cleanDecimal(BigDecimal value) {
        if (value == null) return null;
        if (value.toString().equalsIgnoreCase("NaN")) return null;
        return value;
    }

    // --- Mapper entity -> DTO ---
    private DietDTO toDTO(Patient p) {
        DietDTO dto = new DietDTO();

        // Patient
        dto.setPatientId(p.getId());
        dto.setAge(p.getAge());
        dto.setGender(p.getGender());
        dto.setWeightKg(cleanDecimal(p.getWeightKg()));
        dto.setHeightCm(cleanDecimal(p.getHeightCm()));
        dto.setBmi(cleanDecimal(p.getBmi()));

        // HealthProfile
        HealthProfile hp = p.getHealthProfile();
        if (hp != null) {
            dto.setDiseaseType(hp.getDiseaseType());
            dto.setSeverity(hp.getSeverity());
            dto.setPhysicalActivityLevel(hp.getPhysicalActivityLevel());
            dto.setDailyCaloricIntake(hp.getDailyCaloricIntake());
            dto.setCholesterolMgDl(cleanDecimal(hp.getCholesterolMgDl()));
            dto.setBloodPressureMmhg(hp.getBloodPressureMmhg());
            dto.setGlucoseMgDl(cleanDecimal(hp.getGlucoseMgDl()));
        }

        // DietPreference
        DietPreference dp = p.getDietPreference();
        if (dp != null) {
            dto.setDietaryRestrictions(dp.getDietaryRestrictions());
            dto.setAllergies(dp.getAllergies());
            dto.setPreferredCuisine(dp.getPreferredCuisine());
            dto.setWeeklyExerciseFrequency(dp.getWeeklyExerciseFrequency());
            dto.setAdherenceToDiet(cleanDecimal(dp.getAdherenceToDiet()));
        }

        return dto;
    }
}