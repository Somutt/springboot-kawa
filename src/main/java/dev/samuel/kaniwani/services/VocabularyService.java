package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.VocabularyDTO;
import dev.samuel.kaniwani.controllers.utils.VocabularyUtils;
import dev.samuel.kaniwani.entities.Vocabulary;
import dev.samuel.kaniwani.repositories.VocabularyRepository;
import dev.samuel.kaniwani.services.mappers.VocabularyMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class VocabularyService {
    private final VocabularyRepository repository;
    private final VocabularyMapper mapper;
    private final VocabularyUtils utils;

    public VocabularyService(VocabularyRepository repository, VocabularyMapper mapper, VocabularyUtils utils) {
        this.repository = repository;
        this.mapper = mapper;
        this.utils = utils;
    }

    public List<VocabularyDTO> findAll() {
        List<Vocabulary> vocabularies = repository.findAll();
        return vocabularies.stream().map(mapper::toDTO).toList();
    }

    public VocabularyDTO findById(String id) {
        UUID vocabularyId = UUID.fromString(id);
        Optional<Vocabulary> vocabularyOptional = repository.findById(vocabularyId);
        return vocabularyOptional.map(mapper::toDTO).orElse(null);
    }

    public VocabularyDTO findByIdeogram(String ideogram) {
        Optional<Vocabulary> vocabularyOptional = repository.findByIdeogram(ideogram);
        return vocabularyOptional.map(mapper::toDTO).orElse(null);
    }

    public Vocabulary save(VocabularyDTO vocabularyDTO) {
        Vocabulary vocabulary = mapper.toEntity(vocabularyDTO);
        return repository.save(vocabulary);
    }

    public void delete(String id) {
        UUID vocabularyId = UUID.fromString(id);
        repository.deleteById(vocabularyId);
    }

    public VocabularyDTO update(String id, VocabularyDTO vocabularyDTO) {
        UUID vocabularyId = UUID.fromString(id);
        Optional<Vocabulary> vocabularyOptional = repository.findById(vocabularyId);
        if (vocabularyOptional.isEmpty()) { return null; }
        Vocabulary vocabulary = vocabularyOptional.get();
        utils.updateVocabularyFromDTO(vocabulary, vocabularyDTO);
        return mapper.toDTO(repository.save(vocabulary));
    }
}
