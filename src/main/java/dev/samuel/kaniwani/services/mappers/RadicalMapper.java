package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiCompDTO;
import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
import dev.samuel.kaniwani.controllers.utils.RadicalUtils;
import dev.samuel.kaniwani.entities.Radical;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RadicalMapper {
    private final RadicalUtils radicalUtils;
    private final KanjiRadicalMapper kanjiRadicalMapper;

    public RadicalMapper(RadicalUtils radicalUtils, KanjiRadicalMapper kanjiRadicalMapper) {
        this.radicalUtils = radicalUtils;
        this.kanjiRadicalMapper = kanjiRadicalMapper;
    }

    public Radical toEntity(RadicalDTO radicalDTO) {
        if (radicalDTO == null) {
            return null;
        }
        Radical radical = new Radical();
        radicalUtils.updateRadicalFromDTO(radical, radicalDTO);
        return radical;
    }

    public RadicalDTO toDTO(Radical radical) {
        if (radical == null) {
            return null;
        }
        String ideogram = radical.getIdeogram();
        String meaning = radical.getMeaning();
        Integer level = radical.getLevel().getNumber();
        List<KanjiCompDTO> kanji = radical.getKanji().stream().map(
                kanjiRadical -> this.kanjiRadicalMapper.toKanjiCompDTO(kanjiRadical.getKanji())).toList();

        return new RadicalDTO(ideogram, meaning, level, kanji);
    }
}
