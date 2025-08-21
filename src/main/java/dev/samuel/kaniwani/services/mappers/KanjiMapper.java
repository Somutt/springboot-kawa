package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiCompDTO;
import dev.samuel.kaniwani.controllers.dtos.KanjiDTO;
import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.repositories.LevelRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class KanjiMapper {
    private final LevelRepository levelRepository;
    private final RadicalMapper radicalMapper;

    public KanjiMapper(LevelRepository levelRepository,
                       RadicalMapper radicalMapper) {
        this.levelRepository = levelRepository;
        this.radicalMapper = radicalMapper;
    }

    public Kanji toEntity(KanjiDTO kanjiDTO) {
        if (kanjiDTO == null) {
            return null;
        }
        Kanji kanji = new Kanji();
        kanji.setIdeogram(kanjiDTO.ideogram());
        kanji.setMeaning(kanjiDTO.meaning());
        kanji.setReading(kanjiDTO.reading());
        kanji.setOnyomi(kanjiDTO.onyomi());
        kanji.setKunyomi(kanjiDTO.kunyomi());
        kanji.setSecondaries(kanjiDTO.secondaries());
        kanji.setLevel(levelRepository.findByNumber(kanjiDTO.level()).orElse(null));
        return kanji;
    }

    public KanjiDTO toDTO(Kanji kanji) {
        if (kanji == null) {
            return null;
        }
        String ideogram = kanji.getIdeogram();
        String meaning = kanji.getMeaning();
        String reading = kanji.getReading();
        String onyomi = kanji.getOnyomi();
        String kunyomi = kanji.getKunyomi();
        String secondaries = kanji.getSecondaries();
        Integer level = kanji.getLevel().getNumber();
        List<RadicalDTO> radicals = kanji.getRadicals().stream().map(
                kanjiRadical -> this.radicalMapper.toDTO(kanjiRadical.getRadical())).toList();

        return new KanjiDTO(ideogram, meaning, reading, onyomi, kunyomi, secondaries, level, radicals);
    }

    public KanjiCompDTO toCompDTO(Kanji kanji) {
        if (kanji == null) {
            return null;
        }
        String ideogram = kanji.getIdeogram();
        String meaning = kanji.getMeaning();
        String reading = kanji.getReading();
        return new KanjiCompDTO(ideogram, meaning, reading);
    }
}
