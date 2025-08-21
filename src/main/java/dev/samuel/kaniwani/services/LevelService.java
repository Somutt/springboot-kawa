package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.LevelDTO;
import dev.samuel.kaniwani.entities.Level;
import dev.samuel.kaniwani.repositories.LevelRepository;
import dev.samuel.kaniwani.services.mappers.LevelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LevelService {
    private final LevelRepository repository;
    private final LevelMapper mapper;

    public LevelService(LevelRepository repository, LevelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<LevelDTO> findAll() {
        List<Level> levels = repository.findAll();
        return levels.stream().map(mapper::toDTO).toList();
    }

    public LevelDTO findById(String id) {
        UUID levelId = UUID.fromString(id);
        Optional<Level> levelOptional = repository.findById(levelId);
        return levelOptional.map(mapper::toDTO).orElse(null);
    }

    public LevelDTO findByNumber(String number) {
        Integer levelNumber = Integer.parseInt(number);
        Optional<Level> levelOptional = repository.findByNumber(levelNumber);
        return levelOptional.map(mapper::toDTO).orElse(null);
    }

    public Level save(LevelDTO levelDTO) {
        Level level = mapper.toEntity(levelDTO);
        return repository.save(level);
    }

    public void delete(String id) {
        UUID levelId = UUID.fromString(id);
        repository.deleteById(levelId);
    }

    public LevelDTO update(String id, LevelDTO levelDTO) {
        UUID levelId = UUID.fromString(id);
        Optional<Level> levelOptional = repository.findById(levelId);
        if (levelOptional.isEmpty()) {
            return null;
        }
        Level level = levelOptional.get();
        level.setNumber(levelDTO.number());
        return mapper.toDTO(repository.save(level));
    }
}
