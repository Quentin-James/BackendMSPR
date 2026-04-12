package fr.healthai.backendmspr.Gym;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gym")
@RequiredArgsConstructor
public class GymController {

    private final GymService gymService;

    @GetMapping
    public ResponseEntity<List<GymDTO>> getAll() {
        return ResponseEntity.ok(gymService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GymDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(gymService.getById(id));
    }

    @PostMapping
    public ResponseEntity<GymDTO> create(@RequestBody GymDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gymService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GymDTO> update(@PathVariable Integer id, @RequestBody GymDTO dto) {
        return ResponseEntity.ok(gymService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        gymService.delete(id);
        return ResponseEntity.noContent().build();
    }
}