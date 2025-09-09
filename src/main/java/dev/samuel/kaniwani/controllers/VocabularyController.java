package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.VocabularyDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Vocabulary;
import dev.samuel.kaniwani.services.VocabularyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/vocabularies")
public class VocabularyController {
    private final VocabularyService service;

    public VocabularyController(VocabularyService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<VocabularyDTO> store(@RequestBody @Valid VocabularyDTO vocabularyDTO) {
        Vocabulary vocabulary = service.save(vocabularyDTO);
        URI uri = URIUtils.createHeaderLocationByIdeogram(vocabulary.getIdeogram());
        return ResponseEntity.created(uri).body(vocabularyDTO);
    }
}
