package dev.samuel.kaniwani.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
public class Radical {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String ideogram;
    @Column(nullable = false)
    private String meaning;

    @ManyToOne
    @JoinColumn(name = "level_id")
    private Level level;

    @OneToMany(mappedBy = "id.radical")
    private final Set<KanjiRadical> kanji = new HashSet<>();

    public Radical() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getIdeogram() {
        return ideogram;
    }

    public void setIdeogram(String ideogram) {
        this.ideogram = ideogram;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Set<KanjiRadical> getKanji() {
        return kanji;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Radical radical = (Radical) o;
        return Objects.equals(id, radical.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Radical ideogram: " + ideogram + ", meaning: " + meaning + ", level: " + level;
    }
}
