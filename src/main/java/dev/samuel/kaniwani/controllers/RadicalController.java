package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Radical;
import dev.samuel.kaniwani.services.RadicalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/radicals")
public class RadicalController {
    private final RadicalService service;

    public RadicalController(RadicalService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RadicalDTO>> index() {
        List<RadicalDTO> radicals = service.findAll();
        return ResponseEntity.ok(radicals);
    }

    @GetMapping("/{ideogram}")
    public ResponseEntity<RadicalDTO> show(@PathVariable String ideogram) {
        RadicalDTO radicalDTO = service.findByIdeogram(ideogram);
        if (radicalDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(radicalDTO);
    }

    @PostMapping
    public ResponseEntity<RadicalDTO> store(@RequestBody @Valid RadicalDTO radicalDTO) {
        Radical radical = service.save(radicalDTO);
        URI uri = URIUtils.createHeaderLocationByIdeogram(radical.getIdeogram());
        return ResponseEntity.created(uri).body(radicalDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable String id) {
        RadicalDTO radicalDTO = service.findById(id);
        if (radicalDTO == null) {
            return ResponseEntity.notFound().build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<RadicalDTO> update(@PathVariable String id, @RequestBody @Valid RadicalDTO radicalDTO) {
        radicalDTO = service.update(id, radicalDTO);
        if (radicalDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(radicalDTO);
    }
}
