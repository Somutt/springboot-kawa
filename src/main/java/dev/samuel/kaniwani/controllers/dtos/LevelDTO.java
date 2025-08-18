package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.*;

public record LevelDTO(
        @NotNull @Min(value = 1, message = "Minimal level number is 1") @Max(value = 99, message = "Max level number is 99")
        Integer number
) {}
