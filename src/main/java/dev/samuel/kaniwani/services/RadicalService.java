package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
import dev.samuel.kaniwani.controllers.utils.RadicalUtils;
import dev.samuel.kaniwani.entities.Radical;
import dev.samuel.kaniwani.repositories.RadicalRepository;
import dev.samuel.kaniwani.services.mappers.RadicalMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class RadicalService {
    private final RadicalRepository repository;
    private final RadicalMapper mapper;
    private final RadicalUtils utils;

    public RadicalService(RadicalRepository repository, RadicalMapper mapper, RadicalUtils utils) {
        this.repository = repository;
        this.mapper = mapper;
        this.utils = utils;
    }

    public List<RadicalDTO> findAll() {
        List<Radical> radicals = repository.findAll();
        return radicals.stream().map(mapper::toDTO).toList();
    }

    public RadicalDTO findById(String id) {
        UUID radicalId = UUID.fromString(id);
        Optional<Radical> radicalOptional = repository.findById(radicalId);
        return radicalOptional.map(mapper::toDTO).orElse(null);
    }

    public RadicalDTO findByIdeogram(String ideogram) {
        Optional<Radical> radicalOptional = repository.findByIdeogram(ideogram);
        return radicalOptional.map(mapper::toDTO).orElse(null);
    }

    public Radical save(RadicalDTO radicalDTO) {
        Radical radical = mapper.toEntity(radicalDTO);
        return repository.save(radical);
    }

    public void delete(String id) {
        UUID radicalId = UUID.fromString(id);
        repository.deleteById(radicalId);
    }

    public RadicalDTO update(String id, RadicalDTO radicalDTO) {
        UUID radicalId = UUID.fromString(id);
        Optional<Radical> radicalOptional = repository.findById(radicalId);
        if (radicalOptional.isEmpty()) {
            return null;
        }
        Radical radical = radicalOptional.get();
        utils.updateRadicalFromDTO(radical, radicalDTO);
        return mapper.toDTO(repository.save(radical));
    }
}
