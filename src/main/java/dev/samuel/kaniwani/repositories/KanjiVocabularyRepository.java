package dev.samuel.kaniwani.repositories;

import dev.samuel.kaniwani.entities.KanjiVocabulary;
import dev.samuel.kaniwani.entities.embedded_pk.KanjiVocabularyPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KanjiVocabularyRepository extends JpaRepository<KanjiVocabulary, KanjiVocabularyPK> {}
