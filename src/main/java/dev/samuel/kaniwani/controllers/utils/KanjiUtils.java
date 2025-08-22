package dev.samuel.kaniwani.controllers.utils;

import dev.samuel.kaniwani.controllers.dtos.KanjiDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.repositories.LevelRepository;
import org.springframework.stereotype.Component;

@Component
public class KanjiUtils {
    private final LevelRepository levelRepository;

    public KanjiUtils(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public void updateKanjiFromDTO(Kanji kanji, KanjiDTO kanjiDTO) {
        kanji.setIdeogram(kanjiDTO.ideogram());
        kanji.setMeaning(kanjiDTO.meaning());
        kanji.setReading(kanjiDTO.reading());
        kanji.setOnyomi(kanjiDTO.onyomi());
        kanji.setKunyomi(kanjiDTO.kunyomi());
        kanji.setSecondaries(kanjiDTO.secondaries());
        kanji.setLevel(levelRepository.findByNumber(kanjiDTO.level()).orElse(null));
    }
}
