package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;

public record RadicalCompDTO(
        @NotBlank String ideogram,
        @NotBlank String meaning
) {}
