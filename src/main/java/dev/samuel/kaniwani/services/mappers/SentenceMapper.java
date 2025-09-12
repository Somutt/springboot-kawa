package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.SentenceCompDTO;
import dev.samuel.kaniwani.controllers.dtos.SentenceDTO;
import dev.samuel.kaniwani.entities.Sentence;
import dev.samuel.kaniwani.repositories.VocabularyRepository;
import org.springframework.stereotype.Component;

@Component
public class SentenceMapper {
    private final VocabularyRepository vocabularyRepository;

    public SentenceMapper(VocabularyRepository vocabularyRepository) {
        this.vocabularyRepository = vocabularyRepository;
    }

    public Sentence toEntity(SentenceDTO sentenceDTO) {
        if (sentenceDTO == null) { return null; }
        Sentence sentence = new Sentence();
        sentence.setSentence(sentenceDTO.sentence());
        sentence.setTranslation(sentenceDTO.translation());
        sentence.setVocabulary(vocabularyRepository.findByIdeogram(sentenceDTO.vocabulary()).orElse(null));
        return sentence;
    }

    public SentenceDTO toDTO(Sentence sentence) {
        if (sentence == null) { return null; }
        return new SentenceDTO(sentence.getSentence(), sentence.getTranslation(), sentence.getVocabulary().getIdeogram());
    }

    public SentenceCompDTO toCompDTO(Sentence sentence) {
        if (sentence == null) { return null; }
        return new SentenceCompDTO(sentence.getSentence(), sentence.getTranslation());
    }
}
