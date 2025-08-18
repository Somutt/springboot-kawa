package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.LevelDTO;
import dev.samuel.kaniwani.entities.Level;
import dev.samuel.kaniwani.repositories.LevelRepository;
import dev.samuel.kaniwani.services.mappers.LevelMapper;
import org.springframework.stereotype.Service;

@Service
public class LevelService {
    private final LevelRepository repository;
    private final LevelMapper mapper;

    public LevelService(LevelRepository repository, LevelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Level save(LevelDTO levelDTO) {
        Level level = mapper.toEntity(levelDTO);
        return repository.save(level);
    }
}
