package fr.healthai.backendmspr.Nutrition;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nutrition")
@RequiredArgsConstructor
@Tag(name = "Nutrition", description = "Gestion des journaux nutritionnels")
public class NutritionController {

    private final NutritionService nutritionService;

    @GetMapping
    @Operation(summary = "Lister les journaux nutritionnels")
    public ResponseEntity<List<NutritionDTO>> getAll() {
        return ResponseEntity.ok(nutritionService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recuperer un journal nutritionnel par ID")
    public ResponseEntity<NutritionDTO> getById(@Parameter(description = "ID du journal nutritionnel") @PathVariable Integer id) {
        return ResponseEntity.ok(nutritionService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Creer un journal nutritionnel")
    public ResponseEntity<NutritionDTO> create(@RequestBody NutritionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(nutritionService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre a jour un journal nutritionnel")
    public ResponseEntity<NutritionDTO> update(@Parameter(description = "ID du journal nutritionnel") @PathVariable Integer id, @RequestBody NutritionDTO dto) {
        return ResponseEntity.ok(nutritionService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un journal nutritionnel")
    public ResponseEntity<Void> delete(@Parameter(description = "ID du journal nutritionnel") @PathVariable Integer id) {
        nutritionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}