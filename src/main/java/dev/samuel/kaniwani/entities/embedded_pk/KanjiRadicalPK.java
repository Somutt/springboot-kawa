package dev.samuel.kaniwani.entities.embedded_pk;

import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.Radical;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Objects;

@Embeddable
public class KanjiRadicalPK {
    @ManyToOne
    @JoinColumn(name = "kanji_id")
    private Kanji kanji;

    @ManyToOne
    @JoinColumn(name = "radical_id")
    private Radical radical;

    public KanjiRadicalPK() {}

    public Kanji getKanji() {
        return kanji;
    }

    public void setKanji(Kanji kanji) {
        this.kanji = kanji;
    }

    public Radical getRadical() {
        return radical;
    }

    public void setRadical(Radical radical) {
        this.radical = radical;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KanjiRadicalPK that = (KanjiRadicalPK) o;
        return Objects.equals(kanji, that.kanji) && Objects.equals(radical, that.radical);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kanji, radical);
    }

    @Override
    public String toString() {
        return "KanjiRadicalPK";
    }
}
