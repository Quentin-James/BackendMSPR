package fr.healthai.backendmspr.Diet;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diet")
@RequiredArgsConstructor
@Tag(name = "Diet", description = "Gestion des preferences alimentaires")
public class DietController {

    private final DietService dietService;

    @GetMapping
    @Operation(summary = "Lister les preferences alimentaires")
    public ResponseEntity<List<DietDTO>> getAll() {
        return ResponseEntity.ok(dietService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recuperer une preference alimentaire par ID")
    public ResponseEntity<DietDTO> getById(@Parameter(description = "ID de la preference alimentaire") @PathVariable Integer id) {
        return ResponseEntity.ok(dietService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Creer une preference alimentaire")
    public ResponseEntity<DietDTO> create(@RequestBody DietDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dietService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre a jour une preference alimentaire")
    public ResponseEntity<DietDTO> update(@Parameter(description = "ID de la preference alimentaire") @PathVariable Integer id, @RequestBody DietDTO dto) {
        return ResponseEntity.ok(dietService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une preference alimentaire")
    public ResponseEntity<Void> delete(@Parameter(description = "ID de la preference alimentaire") @PathVariable Integer id) {
        dietService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
