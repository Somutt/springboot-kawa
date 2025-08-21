package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.KanjiCompDTO;
import dev.samuel.kaniwani.controllers.dtos.RadicalCompDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.Radical;
import org.springframework.stereotype.Component;

@Component
public class KanjiRadicalMapper {

    public KanjiRadicalMapper() {}

    public RadicalCompDTO toRadicalCompDTO(Radical radical) {
        if (radical == null) {
            return null;
        }
        String ideogram = radical.getIdeogram();
        String meaning = radical.getMeaning();
        return new RadicalCompDTO(ideogram, meaning);
    }

    public KanjiCompDTO toKanjiCompDTO(Kanji kanji) {
        if (kanji == null) {
            return null;
        }
        String ideogram = kanji.getIdeogram();
        String meaning = kanji.getMeaning();
        String reading = kanji.getReading();
        return new KanjiCompDTO(ideogram, meaning, reading);
    }
}
