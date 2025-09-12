package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.SentenceDTO;
import dev.samuel.kaniwani.entities.Sentence;
import dev.samuel.kaniwani.repositories.SentenceRepository;
import dev.samuel.kaniwani.services.mappers.SentenceMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SentenceService {
    private final SentenceRepository repository;
    private final SentenceMapper mapper;

    public SentenceService(SentenceRepository repository, SentenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<SentenceDTO> findAll() {
        List<Sentence> sentences = repository.findAll();
        return sentences.stream().map(mapper::toDTO).toList();
    }

    public SentenceDTO findById(String id) {
        UUID sentenceId = UUID.fromString(id);
        Optional<Sentence> sentenceOptional = repository.findById(sentenceId);
        return sentenceOptional.map(mapper::toDTO).orElse(null);
    }

    public Sentence save(SentenceDTO sentenceDTO) {
        Sentence sentence = mapper.toEntity(sentenceDTO);
        return repository.save(sentence);
    }

    public void delete(String id) {
        UUID sentenceId = UUID.fromString(id);
        repository.deleteById(sentenceId);
    }
}
