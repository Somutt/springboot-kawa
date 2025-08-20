package dev.samuel.kaniwani.entities;

import dev.samuel.kaniwani.entities.embedded_pk.KanjiRadicalPK;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Table;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Objects;

@Entity
@Table(name = "kanji_radical")
@EntityListeners(AuditingEntityListener.class)
public class KanjiRadical {
    @EmbeddedId
    private final KanjiRadicalPK id = new KanjiRadicalPK();

    public KanjiRadical() {}

    public KanjiRadical(Kanji kanji, Radical radical) {
        id.setKanji(kanji);
        id.setRadical(radical);
    }

    public KanjiRadicalPK getId() {
        return id;
    }

    public Kanji getKanji() {
        return id.getKanji();
    }

    public Radical getRadical() {
        return id.getRadical();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KanjiRadical that = (KanjiRadical) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Kanji_Radical - Kanji: " + getKanji().getIdeogram() + ", Radical: " + getRadical().getIdeogram();
    }
}
