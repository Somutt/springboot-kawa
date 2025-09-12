package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.SentenceDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Sentence;
import dev.samuel.kaniwani.services.SentenceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/sentences")
public class SentenceController {
    private final SentenceService service;

    public SentenceController(SentenceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<SentenceDTO>> index() {
        List<SentenceDTO> sentences = service.findAll();
        return ResponseEntity.ok(sentences);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SentenceDTO> show(@PathVariable @Valid String id) {
        SentenceDTO sentenceDTO = service.findById(id);
        if (sentenceDTO == null) { return ResponseEntity.notFound().build(); }
        return ResponseEntity.ok(sentenceDTO);
    }

    @PostMapping
    public ResponseEntity<SentenceDTO> store(@RequestBody @Valid SentenceDTO sentenceDTO) {
        Sentence sentence = service.save(sentenceDTO);
        URI uri = URIUtils.createHeaderLocation(sentence.getId());
        return ResponseEntity.created(uri).body(sentenceDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable @Valid String id) {
        SentenceDTO sentenceDTO = service.findById(id);
        if (sentenceDTO == null) { return ResponseEntity.notFound().build(); }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
