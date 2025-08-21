package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.KanjiDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.services.KanjiService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/kanji")
public class KanjiController {
    private final KanjiService service;

    public KanjiController(KanjiService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<KanjiDTO>> index() {
        List<KanjiDTO> kanji = service.findAll();
        return ResponseEntity.ok(kanji);
    }

    @GetMapping("/{ideogram}")
    public ResponseEntity<KanjiDTO> show(@PathVariable String ideogram) {
        KanjiDTO kanjiDTO = service.findByIdeogram(ideogram);
        if (kanjiDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(kanjiDTO);
    }

    @PostMapping
    public ResponseEntity<KanjiDTO> save(@RequestBody @Valid KanjiDTO kanjiDTO) {
        Kanji kanji = service.save(kanjiDTO);
        URI uri = URIUtils.createHeaderLocationByIdeogram(kanji.getIdeogram());
        return ResponseEntity.created(uri).body(kanjiDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable String id) {
        KanjiDTO kanjiDTO = service.findById(id);
        if (kanjiDTO == null) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<KanjiDTO> update(@PathVariable String id, @RequestBody @Valid KanjiDTO kanjiDTO) {
        kanjiDTO = service.update(id, kanjiDTO);
        if (kanjiDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(kanjiDTO);
    }
}
