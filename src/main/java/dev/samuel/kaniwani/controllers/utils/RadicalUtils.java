package dev.samuel.kaniwani.controllers.utils;

import dev.samuel.kaniwani.controllers.dtos.RadicalDTO;
import dev.samuel.kaniwani.entities.Radical;
import dev.samuel.kaniwani.repositories.LevelRepository;
import org.springframework.stereotype.Component;

@Component
public class RadicalUtils {
    private final LevelRepository levelRepository;

    public RadicalUtils(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public void updateRadicalFromDTO(Radical radical, RadicalDTO radicalDTO) {
        radical.setIdeogram(radicalDTO.ideogram());
        radical.setMeaning(radicalDTO.meaning());
        radical.setLevel(levelRepository.findByNumber(radicalDTO.level()).orElse(null));
    }
}
