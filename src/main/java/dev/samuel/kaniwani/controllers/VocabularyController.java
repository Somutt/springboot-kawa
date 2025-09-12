package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.VocabularyDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Vocabulary;
import dev.samuel.kaniwani.services.VocabularyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/vocabularies")
public class VocabularyController {
    private final VocabularyService service;

    public VocabularyController(VocabularyService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<VocabularyDTO>> index() {
        List<VocabularyDTO> vocabularies = service.findAll();
        return ResponseEntity.ok(vocabularies);
    }

    @GetMapping("/{ideogram}")
    public ResponseEntity<VocabularyDTO> show(@PathVariable String ideogram) {
        VocabularyDTO vocabularyDTO = service.findByIdeogram(ideogram);
        if (vocabularyDTO == null) { return ResponseEntity.notFound().build(); }
        return ResponseEntity.ok(vocabularyDTO);
    }

    @PostMapping
    public ResponseEntity<VocabularyDTO> store(@RequestBody @Valid VocabularyDTO vocabularyDTO) {
        Vocabulary vocabulary = service.save(vocabularyDTO);
        URI uri = URIUtils.createHeaderLocationByIdeogram(vocabulary.getIdeogram());
        return ResponseEntity.created(uri).body(vocabularyDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable String id) {
        VocabularyDTO vocabularyDTO = service.findById(id);
        if (vocabularyDTO == null) { return ResponseEntity.notFound().build(); }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<VocabularyDTO> update(@PathVariable String id, @RequestBody @Valid VocabularyDTO vocabularyDTO) {
        vocabularyDTO = service.update(id, vocabularyDTO);
        if (vocabularyDTO == null) { return ResponseEntity.notFound().build(); }
        return ResponseEntity.ok(vocabularyDTO);
    }
}
