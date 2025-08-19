package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RadicalDTO(
        @NotBlank
        String ideogram,
        @NotBlank
        String meaning,
        @NotNull
        Integer level
) {}
