package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RadicalDTO(
        @NotBlank String ideogram,
        @NotBlank String meaning,
        @NotNull Integer level,
        List<KanjiCompDTO> kanji
) {}
