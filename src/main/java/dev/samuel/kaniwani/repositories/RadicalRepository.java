package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.Radical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RadicalRepository extends JpaRepository<Radical, UUID> {
    Optional<Radical> findByIdeogram(String ideogram);
}
