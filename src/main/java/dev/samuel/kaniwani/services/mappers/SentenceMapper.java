package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.SentenceDTO;
import dev.samuel.kaniwani.entities.Sentence;
import org.springframework.stereotype.Component;

@Component
public class SentenceMapper {
    public SentenceMapper() {}

    public Sentence toEntity(SentenceDTO sentenceDTO) {
        if (sentenceDTO == null) { return null; }
        Sentence sentence = new Sentence();
        sentence.setSentence(sentenceDTO.sentence());
        sentence.setTranslation(sentenceDTO.translation());
        return sentence;
    }

    public SentenceDTO toDTO(Sentence sentence) {
        if (sentence == null) { return null; }
        return new SentenceDTO(sentence.getSentence(), sentence.getTranslation());
    }
}
