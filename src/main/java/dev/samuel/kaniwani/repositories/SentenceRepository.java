package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.Sentence;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SentenceRepository extends JpaRepository<Sentence, UUID> {}
