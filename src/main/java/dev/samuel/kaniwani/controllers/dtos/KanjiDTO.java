package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record KanjiDTO(
        @NotBlank String ideogram,
        @NotBlank String meaning,
        @NotBlank String reading,
        String onyomi,
        String kunyomi,
        String secondaries,
        @NotNull Integer level,
        List<RadicalCompDTO> radicals,
        List<VocabularyCompDTO> vocabularies
) {}
