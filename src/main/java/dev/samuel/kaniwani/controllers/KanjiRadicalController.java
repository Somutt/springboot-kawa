package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.KanjiRadicalDTO;
import dev.samuel.kaniwani.services.KanjiRadicalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("kanji-radical")
public class KanjiRadicalController {
    private final KanjiRadicalService service;

    public KanjiRadicalController(KanjiRadicalService service) {
        this.service = service;
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> attach(@PathVariable String id, @RequestBody @Valid KanjiRadicalDTO dto) {
        service.attach(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> detach(@PathVariable String id, @RequestBody @Valid KanjiRadicalDTO dto) {
        service.detach(id, dto);
        return ResponseEntity.ok().build();
    }
}
