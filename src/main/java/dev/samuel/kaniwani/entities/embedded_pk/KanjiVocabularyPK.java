package dev.samuel.kaniwani.entities.embedded_pk;

import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.Vocabulary;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Objects;

@Embeddable
public class KanjiVocabularyPK {
    @ManyToOne
    @JoinColumn(name = "kanji_id")
    private Kanji kanji;

    @ManyToOne
    @JoinColumn(name = "vocabulary_id")
    private Vocabulary vocabulary;

    public KanjiVocabularyPK() {}

    public Kanji getKanji() {
        return kanji;
    }

    public void setKanji(Kanji kanji) {
        this.kanji = kanji;
    }

    public Vocabulary getVocabulary() {
        return vocabulary;
    }

    public void setVocabulary(Vocabulary vocabulary) {
        this.vocabulary = vocabulary;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KanjiVocabularyPK that = (KanjiVocabularyPK) o;
        return Objects.equals(kanji, that.kanji) && Objects.equals(vocabulary, that.vocabulary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kanji, vocabulary);
    }

    @Override
    public String toString() {
        return "KanjiVocabularyPK";
    }
}
