package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiDTO;
import dev.samuel.kaniwani.controllers.dtos.RadicalCompDTO;
import dev.samuel.kaniwani.controllers.dtos.VocabularyCompDTO;
import dev.samuel.kaniwani.controllers.utils.KanjiUtils;
import dev.samuel.kaniwani.entities.Kanji;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class KanjiMapper {
    private final KanjiUtils kanjiUtils;
    private final KanjiRadicalMapper kanjiRadicalMapper;
    private final KanjiVocabularyMapper kanjiVocabularyMapper;

    public KanjiMapper(KanjiUtils kanjiUtils,
                       KanjiRadicalMapper kanjiRadicalMapper,
                       KanjiVocabularyMapper kanjiVocabularyMapper) {
        this.kanjiUtils = kanjiUtils;
        this.kanjiRadicalMapper = kanjiRadicalMapper;
        this.kanjiVocabularyMapper = kanjiVocabularyMapper;
    }

    public Kanji toEntity(KanjiDTO kanjiDTO) {
        if (kanjiDTO == null) { return null; }
        Kanji kanji = new Kanji();
        kanjiUtils.updateKanjiFromDTO(kanji, kanjiDTO);
        return kanji;
    }

    public KanjiDTO toDTO(Kanji kanji) {
        if (kanji == null) { return null; }
        String ideogram = kanji.getIdeogram();
        String meaning = kanji.getMeaning();
        String reading = kanji.getReading();
        String onyomi = kanji.getOnyomi();
        String kunyomi = kanji.getKunyomi();
        String secondaries = kanji.getSecondaries();
        Integer level = kanji.getLevel().getNumber();
        List<RadicalCompDTO> radicals = kanji.getRadicals().stream().map(
                kanjiRadical -> this.kanjiRadicalMapper.toRadicalCompDTO(kanjiRadical.getRadical())).toList();
        List<VocabularyCompDTO> vocabularies = kanji.getVocabularies().stream().map(
                kanjiVocabulary -> this.kanjiVocabularyMapper.toVocabularyCompDTO(kanjiVocabulary.getVocabulary())
        ).toList();

        return new KanjiDTO(ideogram, meaning, reading, onyomi, kunyomi, secondaries, level, radicals, vocabularies);
    }
}
