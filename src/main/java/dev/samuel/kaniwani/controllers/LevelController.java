package dev.samuel.kaniwani.controllers;

import dev.samuel.kaniwani.controllers.dtos.LevelDTO;
import dev.samuel.kaniwani.controllers.utils.URIUtils;
import dev.samuel.kaniwani.entities.Level;
import dev.samuel.kaniwani.services.LevelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/levels")
public class LevelController {
    private final LevelService service;

    public LevelController(LevelService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LevelDTO> store(@RequestBody @Valid LevelDTO levelDTO) {
        Level level = service.save(levelDTO);
        URI uri = URIUtils.createHeaderLocation(level.getId());
        return ResponseEntity.created(uri).body(levelDTO);
    }
}
