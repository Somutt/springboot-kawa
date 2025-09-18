package dev.samuel.kaniwani.controllers.dtos;

import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

public record KanjiVocabularyDTO(
        @NotNull List<UUID> kanjiId
) {}
