package fr.healthai.backendmspr.Diet;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diet")
@RequiredArgsConstructor
public class DietController {

    private final DietService dietService;

    @GetMapping
    public ResponseEntity<List<DietDTO>> getAll() {
        return ResponseEntity.ok(dietService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DietDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(dietService.getById(id));
    }

    @PostMapping
    public ResponseEntity<DietDTO> create(@RequestBody DietDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dietService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DietDTO> update(@PathVariable Integer id, @RequestBody DietDTO dto) {
        return ResponseEntity.ok(dietService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        dietService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
