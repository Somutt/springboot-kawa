package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiCompDTO;
import dev.samuel.kaniwani.controllers.dtos.SentenceCompDTO;
import dev.samuel.kaniwani.controllers.dtos.VocabularyDTO;
import dev.samuel.kaniwani.controllers.utils.VocabularyUtils;
import dev.samuel.kaniwani.entities.Vocabulary;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VocabularyMapper {
    private final VocabularyUtils vocabularyUtils;
    private final SentenceMapper sentenceMapper;
    private final KanjiVocabularyMapper kanjiVocabularyMapper;

    public VocabularyMapper(VocabularyUtils vocabularyUtils,
                            SentenceMapper sentenceMapper,
                            KanjiVocabularyMapper kanjiVocabularyMapper) {
        this.vocabularyUtils = vocabularyUtils;
        this.sentenceMapper = sentenceMapper;
        this.kanjiVocabularyMapper = kanjiVocabularyMapper;
    }

    public Vocabulary toEntity(VocabularyDTO vocabularyDTO) {
        if (vocabularyDTO == null) { return null; }
        Vocabulary vocabulary = new Vocabulary();
        vocabularyUtils.updateVocabularyFromDTO(vocabulary, vocabularyDTO);
        return vocabulary;
    }

    public VocabularyDTO toDTO(Vocabulary vocabulary) {
        if (vocabulary == null) { return null; }
        String meaning = vocabulary.getMeaning();
        String ideogram = vocabulary.getIdeogram();
        String reading = vocabulary.getReading();
        String wordType = vocabulary.getWordType();
        String secondaryMeaning = vocabulary.getSecondaryMeaning();
        String secondaryReading = vocabulary.getSecondaryReading();
        Integer level = vocabulary.getLevel().getNumber();
        List<SentenceCompDTO> sentences = vocabulary.getSentences().stream().map(sentenceMapper::toCompDTO).toList();
        List<KanjiCompDTO> kanji = vocabulary.getKanji().stream().map(
                kanjiVocabulary -> this.kanjiVocabularyMapper.toKanjiCompDTO(kanjiVocabulary.getKanji())
        ).toList();

        return new VocabularyDTO(meaning, ideogram, reading, wordType,
                                secondaryMeaning, secondaryReading, level,
                                sentences, kanji);
    }
}
