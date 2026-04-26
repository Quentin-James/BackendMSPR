package fr.healthai.backendmspr.Gym;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gym")
@RequiredArgsConstructor
@Tag(name = "Gym", description = "Gestion des sessions de sport")
public class GymController {

    private final GymService gymService;

    @GetMapping
    @Operation(summary = "Lister les sessions de sport")
    public ResponseEntity<List<GymDTO>> getAll() {
        return ResponseEntity.ok(gymService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recuperer une session de sport par ID")
    public ResponseEntity<GymDTO> getById(@Parameter(description = "ID de la session de sport") @PathVariable Integer id) {
        return ResponseEntity.ok(gymService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Creer une session de sport")
    public ResponseEntity<GymDTO> create(@RequestBody GymDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gymService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre a jour une session de sport")
    public ResponseEntity<GymDTO> update(@Parameter(description = "ID de la session de sport") @PathVariable Integer id, @RequestBody GymDTO dto) {
        return ResponseEntity.ok(gymService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une session de sport")
    public ResponseEntity<Void> delete(@Parameter(description = "ID de la session de sport") @PathVariable Integer id) {
        gymService.delete(id);
        return ResponseEntity.noContent().build();
    }
}