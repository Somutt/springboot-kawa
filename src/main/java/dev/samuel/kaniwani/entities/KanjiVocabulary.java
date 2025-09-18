package dev.samuel.kaniwani.entities;

import dev.samuel.kaniwani.entities.embedded_pk.KanjiVocabularyPK;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Table;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Objects;

@Entity
@Table(name = "kanji_vocabulary")
@EntityListeners(AuditingEntityListener.class)
public class KanjiVocabulary {
    @EmbeddedId
    private final KanjiVocabularyPK id = new KanjiVocabularyPK();

    public KanjiVocabulary() {}

    public KanjiVocabulary(Kanji kanji, Vocabulary vocabulary) {
        id.setKanji(kanji);
        id.setVocabulary(vocabulary);
    }

    public KanjiVocabularyPK getId() {
        return id;
    }

    public Kanji getKanji() {
        return id.getKanji();
    }

    public Vocabulary getVocabulary() {
        return id.getVocabulary();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KanjiVocabulary that = (KanjiVocabulary) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Kanji_Vocabulary - Kanji: " + getKanji().getIdeogram() + ", Vocabulary: " + getVocabulary().getIdeogram();
    }
}
