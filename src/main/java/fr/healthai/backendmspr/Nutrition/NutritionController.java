package fr.healthai.backendmspr.Nutrition;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nutrition")
@RequiredArgsConstructor
public class NutritionController {

    private final NutritionService nutritionService;

    @GetMapping
    public ResponseEntity<List<NutritionDTO>> getAll() {
        return ResponseEntity.ok(nutritionService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NutritionDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(nutritionService.getById(id));
    }

    @PostMapping
    public ResponseEntity<NutritionDTO> create(@RequestBody NutritionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(nutritionService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NutritionDTO> update(@PathVariable Integer id, @RequestBody NutritionDTO dto) {
        return ResponseEntity.ok(nutritionService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        nutritionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}