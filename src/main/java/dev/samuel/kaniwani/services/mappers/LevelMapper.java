package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.*;
import dev.samuel.kaniwani.entities.Level;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class LevelMapper {
    private final RadicalMapper radicalMapper;
    private final KanjiMapper kanjiMapper;

    public LevelMapper(RadicalMapper radicalMapper, KanjiMapper kanjiMapper) {
        this.radicalMapper = radicalMapper;
        this.kanjiMapper = kanjiMapper;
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
        List<RadicalCompDTO> radicals = level.getRadicals().stream().map(this.radicalMapper::toCompDTO).toList();
        List<KanjiCompDTO> kanji = level.getKanji().stream().map(this.kanjiMapper::toCompDTO).toList();
        return new LevelDTO(number, radicals, kanji);
    }
}
