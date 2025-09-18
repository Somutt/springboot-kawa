package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.KanjiVocabularyDTO;
import dev.samuel.kaniwani.services.KanjiVocabularyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("kanji-vocabulary")
public class KanjiVocabularyController {
    private final KanjiVocabularyService service;

    public KanjiVocabularyController(KanjiVocabularyService service) {
        this.service = service;
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> attach(@PathVariable String id, @RequestBody @Valid KanjiVocabularyDTO dto) {
        service.attach(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> detach(@PathVariable String id, @RequestBody @Valid KanjiVocabularyDTO dto) {
        service.detach(id, dto);
        return ResponseEntity.ok().build();
    }
}
