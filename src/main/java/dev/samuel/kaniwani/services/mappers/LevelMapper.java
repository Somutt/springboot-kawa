package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.*;
import dev.samuel.kaniwani.entities.Level;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class LevelMapper {
    private final KanjiRadicalMapper kanjiRadicalMapper;

    public LevelMapper(KanjiRadicalMapper kanjiRadicalMapper) {
        this.kanjiRadicalMapper = kanjiRadicalMapper;
    }

    public Level toEntity(LevelDTO levelDTO) {
        if (levelDTO == null) {
            return null;
        }
        Level level = new Level();
        level.setNumber(levelDTO.number());
        return level;
    }

    public LevelDTO toDTO(Level level) {
        if (level == null) {
            return null;
        }
        Integer number = level.getNumber();
        List<RadicalCompDTO> radicals = level.getRadicals().stream().map(this.kanjiRadicalMapper::toRadicalCompDTO).toList();
        List<KanjiCompDTO> kanji = level.getKanji().stream().map(this.kanjiRadicalMapper::toKanjiCompDTO).toList();
        return new LevelDTO(number, radicals, kanji);
    }
}
