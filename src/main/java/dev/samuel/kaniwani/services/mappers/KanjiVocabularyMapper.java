package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiCompDTO;
import dev.samuel.kaniwani.controllers.dtos.VocabularyCompDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.Vocabulary;
import org.springframework.stereotype.Component;

@Component
public class KanjiVocabularyMapper {

    public KanjiVocabularyMapper() {}

    public VocabularyCompDTO toVocabularyCompDTO(Vocabulary vocabulary) {
        if (vocabulary == null) { return null; }
        String meaning = vocabulary.getMeaning();
        String ideogram = vocabulary.getIdeogram();
        String reading = vocabulary.getReading();
        return new VocabularyCompDTO(meaning, ideogram, reading);
    }

    public KanjiCompDTO toKanjiCompDTO(Kanji kanji) {
        if (kanji == null) { return null; }
        String ideogram = kanji.getIdeogram();
        String meaning = kanji.getMeaning();
        String reading = kanji.getReading();
        return new KanjiCompDTO(ideogram, meaning, reading);
    }
}
