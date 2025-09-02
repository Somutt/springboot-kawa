package dev.samuel.kaniwani.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
public class Level {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private Integer number;

    @OneToMany(mappedBy = "level", cascade = CascadeType.ALL)
    private final Set<Radical> radicals = new HashSet<>();

    @OneToMany(mappedBy = "level", cascade = CascadeType.ALL)
    private final Set<Kanji> kanji = new HashSet<>();

    @OneToMany(mappedBy = "level")
    private final Set<Vocabulary> vocabularies = new HashSet<>();

    public Level() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Set<Radical> getRadicals() {
        return radicals;
    }

    public Set<Kanji> getKanji() {
        return kanji;
    }

    public Set<Vocabulary> getVocabularies() {
        return vocabularies;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Level level = (Level) o;
        return Objects.equals(id, level.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Level number: " + number;
    }
}
