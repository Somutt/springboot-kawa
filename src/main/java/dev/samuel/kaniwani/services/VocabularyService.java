package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.VocabularyDTO;
import dev.samuel.kaniwani.controllers.utils.VocabularyUtils;
import dev.samuel.kaniwani.entities.Vocabulary;
import dev.samuel.kaniwani.repositories.VocabularyRepository;
import dev.samuel.kaniwani.services.mappers.VocabularyMapper;
import org.springframework.stereotype.Service;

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

    public Vocabulary save(VocabularyDTO vocabularyDTO) {
        Vocabulary vocabulary = mapper.toEntity(vocabularyDTO);
        return repository.save(vocabulary);
    }
}
