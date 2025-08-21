package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.Kanji;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface KanjiRepository extends JpaRepository<Kanji, UUID> {
    Optional<Kanji> findByIdeogram(String ideogram);
}
