package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.RadicalCompDTO;
import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
import dev.samuel.kaniwani.entities.Radical;
import dev.samuel.kaniwani.repositories.LevelRepository;
import org.springframework.stereotype.Component;

@Component
public class RadicalMapper {
    private final LevelRepository levelRepository;

    public RadicalMapper(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public Radical toEntity(RadicalDTO radicalDTO) {
        if (radicalDTO == null) {
            return null;
        }
        Radical radical = new Radical();
        radical.setIdeogram(radicalDTO.ideogram());
        radical.setMeaning(radicalDTO.meaning());
        radical.setLevel(levelRepository.findByNumber(radicalDTO.level()).orElse(null));
        return radical;
    }

    public RadicalDTO toDTO(Radical radical) {
        if (radical == null) {
            return null;
        }
        String ideogram = radical.getIdeogram();
        String meaning = radical.getMeaning();
        Integer level = radical.getLevel().getNumber();
        return new RadicalDTO(ideogram, meaning, level);
    }

    public RadicalCompDTO toCompDTO(Radical radical) {
        if (radical == null) {
            return null;
        }
        String ideogram = radical.getIdeogram();
        String meaning = radical.getMeaning();
        return new RadicalCompDTO(ideogram, meaning);
    }
}
