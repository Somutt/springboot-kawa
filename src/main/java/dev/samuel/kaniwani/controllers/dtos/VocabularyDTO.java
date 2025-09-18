package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record VocabularyDTO(
        @NotBlank String meaning,
        @NotBlank String ideogram,
        @NotBlank String reading,
        @NotBlank String wordType,
        String secondaryMeaning,
        String secondaryReading,
        @NotNull Integer level,
        List<SentenceCompDTO> sentences,
        List<KanjiCompDTO> kanji
) {}

