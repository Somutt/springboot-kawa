package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;

public record SentenceDTO(
     @NotBlank String sentence,
     @NotBlank String translation,
     @NotBlank String vocabulary
) {}
