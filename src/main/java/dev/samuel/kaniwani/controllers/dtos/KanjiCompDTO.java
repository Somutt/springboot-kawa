package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotBlank;

public record KanjiCompDTO(
      @NotBlank String ideogram,
      @NotBlank String meaning,
      @NotBlank String reading
) {}
