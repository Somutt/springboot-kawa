package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface LevelRepository extends JpaRepository<Level, UUID> {
    Optional<Level> findByNumber(Integer number);
}
