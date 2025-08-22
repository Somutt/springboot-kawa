package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.KanjiRadical;
import dev.samuel.kaniwani.entities.embedded_pk.KanjiRadicalPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KanjiRadicalRepository extends JpaRepository<KanjiRadical, KanjiRadicalPK> {}