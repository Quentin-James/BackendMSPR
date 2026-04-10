package fr.healthai.backendmspr.Nutrition;

import fr.healthai.backendmspr.Entity.Category;
import fr.healthai.backendmspr.Entity.Food;
import fr.healthai.backendmspr.Entity.MealType;
import fr.healthai.backendmspr.Entity.NutritionLog;
import fr.healthai.backendmspr.Nutrition.Repository.CategoryRepository;
import fr.healthai.backendmspr.Nutrition.Repository.FoodRepository;
import fr.healthai.backendmspr.Nutrition.Repository.MealTypeRepository;
import fr.healthai.backendmspr.Nutrition.Repository.NutritionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NutritionService {

    private final NutritionRepository nutritionRepository;
    private final FoodRepository foodRepository;
    private final CategoryRepository categoryRepository;
    private final MealTypeRepository mealTypeRepository;

    // GET all
    public List<NutritionDTO> getAll() {
        return nutritionRepository.findAllWithDetails()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // GET by id
    public NutritionDTO getById(Integer id) {
        NutritionLog log = nutritionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NutritionLog introuvable : " + id));
        return toDTO(log);
    }

    // POST
    public NutritionDTO create(NutritionDTO dto) {
        NutritionLog log = toEntity(dto);
        return toDTO(nutritionRepository.save(log));
    }

    // PUT
    public NutritionDTO update(Integer id, NutritionDTO dto) {
        NutritionLog log = nutritionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NutritionLog introuvable : " + id));

        log.getFood().setName(dto.getFoodName());
        log.getFood().getCategory().setName(dto.getCategoryName());
        log.getMealType().setName(dto.getMealTypeName());
        log.setCalories(dto.getCalories());
        log.setProtein(dto.getProtein());
        log.setCarbohydrates(dto.getCarbohydrates());
        log.setFat(dto.getFat());
        log.setFiber(dto.getFiber());
        log.setSugars(dto.getSugars());
        log.setSodium(dto.getSodium());
        log.setCholesterol(dto.getCholesterol());
        log.setWaterIntake(dto.getWaterIntake());

        return toDTO(nutritionRepository.save(log));
    }

    // DELETE
    public void delete(Integer id) {
        nutritionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NutritionLog introuvable : " + id));
        nutritionRepository.deleteById(id);
    }

    //Classe pour la gestion des valeurs NaN dans les champs numériques
    private BigDecimal cleanDecimal(BigDecimal value) {
        if (value == null) return null;
        if (value.toString().equalsIgnoreCase("NaN")) return null;
        return value;
    }

    // --- Mappers ---
    private NutritionDTO toDTO(NutritionLog log) {
        NutritionDTO dto = new NutritionDTO();
        dto.setId(log.getId());
        dto.setFoodName(log.getFood().getName());
        dto.setCategoryName(log.getFood().getCategory().getName());
        dto.setMealTypeName(log.getMealType().getName());
        dto.setCalories(cleanDecimal(log.getCalories()));
        dto.setProtein(cleanDecimal(log.getProtein()));
        dto.setCarbohydrates(cleanDecimal(log.getCarbohydrates()));
        dto.setFat(cleanDecimal(log.getFat()));
        dto.setFiber(cleanDecimal(log.getFiber()));
        dto.setSugars(cleanDecimal(log.getSugars()));
        dto.setSodium(cleanDecimal(log.getSodium()));
        dto.setCholesterol(cleanDecimal(log.getCholesterol()));
        dto.setWaterIntake(log.getWaterIntake());
        return dto;
    }

    private NutritionLog toEntity(NutritionDTO dto) {
        // Récupère ou crée la catégorie
        Category category = categoryRepository.findByName(dto.getCategoryName())
                .orElseGet(() -> categoryRepository.save(new Category(null, dto.getCategoryName())));

        // Récupère ou crée le food
        Food food = foodRepository.findByName(dto.getFoodName())
                .orElseGet(() -> foodRepository.save(new Food(null, dto.getFoodName(), category)));

        // Récupère ou crée le meal_type
        MealType mealType = mealTypeRepository.findByName(dto.getMealTypeName())
                .orElseGet(() -> mealTypeRepository.save(new MealType(null, dto.getMealTypeName())));

        NutritionLog log = new NutritionLog();
        log.setFood(food);
        log.setMealType(mealType);
        log.setCalories(cleanDecimal(dto.getCalories()));
        log.setProtein(cleanDecimal(dto.getProtein()));
        log.setCarbohydrates(cleanDecimal(dto.getCarbohydrates()));
        log.setFat(cleanDecimal(dto.getFat()));
        log.setFiber(cleanDecimal(dto.getFiber()));
        log.setSugars(cleanDecimal(dto.getSugars()));
        log.setSodium(cleanDecimal(dto.getSodium()));
        log.setCholesterol(cleanDecimal(dto.getCholesterol()));
        log.setWaterIntake(dto.getWaterIntake());
        return log;
    }
}