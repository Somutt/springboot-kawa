package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiDTO;
import dev.samuel.kaniwani.controllers.dtos.LevelDTO;
import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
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
        List<RadicalDTO> radicals = level.getRadicals().stream().map(this.radicalMapper::toDTO).toList();
        List<KanjiDTO> kanji = level.getKanji().stream().map(this.kanjiMapper::toDTO).toList();
        return new LevelDTO(number, radicals, kanji);
    }
}
