package dev.samuel.kaniwani.controllers.utils;

import dev.samuel.kaniwani.controllers.dtos.VocabularyDTO;
import dev.samuel.kaniwani.entities.Vocabulary;
import dev.samuel.kaniwani.repositories.LevelRepository;
import org.springframework.stereotype.Component;

@Component
public class VocabularyUtils {
    private final LevelRepository levelRepository;

    public VocabularyUtils(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public void updateVocabularyFromDTO(Vocabulary vocabulary, VocabularyDTO vocabularyDTO) {
        vocabulary.setMeaning(vocabularyDTO.meaning());
        vocabulary.setIdeogram(vocabularyDTO.ideogram());
        vocabulary.setReading(vocabularyDTO.reading());
        vocabulary.setWordType(vocabularyDTO.wordType());
        vocabulary.setSecondaryMeaning(vocabularyDTO.secondaryMeaning());
        vocabulary.setSecondaryReading(vocabularyDTO.secondaryReading());
        vocabulary.setLevel(levelRepository.findByNumber(vocabularyDTO.level()).orElse(null));
    }
}
