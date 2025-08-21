package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.LevelDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Level;
import dev.samuel.kaniwani.services.LevelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/levels")
public class LevelController {
    private final LevelService service;

    public LevelController(LevelService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<LevelDTO>> index() {
        List<LevelDTO> levels = service.findAll();
        return ResponseEntity.ok(levels);
    }

    @GetMapping("/{number}")
    public ResponseEntity<LevelDTO> show(@PathVariable String number) {
        LevelDTO levelDTO = service.findByNumber(number);
        if (levelDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(levelDTO);
    }

    @PostMapping
    public ResponseEntity<LevelDTO> store(@RequestBody @Valid LevelDTO levelDTO) {
        Level level = service.save(levelDTO);
        URI uri = URIUtils.createHeaderLocationByNumber(level.getNumber());
        return ResponseEntity.created(uri).body(levelDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable String id) {
        LevelDTO levelDTO = service.findById(id);
        if (levelDTO == null) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<LevelDTO> update(@PathVariable String id, @RequestBody @Valid LevelDTO levelDTO) {
        levelDTO = service.update(id, levelDTO);
        if (levelDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(levelDTO);
    }
}
