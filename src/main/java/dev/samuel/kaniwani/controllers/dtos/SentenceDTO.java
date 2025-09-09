package dev.samuel.kaniwani.controllers.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SentenceDTO(
     @NotBlank String sentence,
     @NotBlank String translation,
     @NotNull UUID vocabulary
) {}
