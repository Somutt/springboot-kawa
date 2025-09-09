package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.Vocabulary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface VocabularyRepository extends JpaRepository<Vocabulary, UUID> {
    Optional<Vocabulary> findByIdeogram(String ideogram);
}
