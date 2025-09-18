package dev.samuel.kaniwani.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
public class Vocabulary {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private String meaning;
    @Column(nullable = false, unique = true)
    private String ideogram;
    @Column(nullable = false)
    private String reading;
    @Column(name = "word_type", nullable = false)
    private String wordType;
    @Column(name = "secondary_meanings")
    private String secondaryMeaning;
    @Column(name = "secondary_readings")
    private String secondaryReading;

    @ManyToOne
    @JoinColumn(name = "level_id")
    private Level level;

    @OneToMany(mappedBy = "vocabulary")
    private Set<Sentence> sentences = new HashSet<>();

    @OneToMany(mappedBy = "id.vocabulary")
    private Set<KanjiVocabulary> kanji = new HashSet<>();

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getIdeogram() {
        return ideogram;
    }

    public void setIdeogram(String ideogram) {
        this.ideogram = ideogram;
    }

    public String getReading() {
        return reading;
    }

    public void setReading(String reading) {
        this.reading = reading;
    }

    public String getWordType() {
        return wordType;
    }

    public void setWordType(String wordType) {
        this.wordType = wordType;
    }

    public String getSecondaryMeaning() {
        return secondaryMeaning;
    }

    public void setSecondaryMeaning(String secondaryMeaning) {
        this.secondaryMeaning = secondaryMeaning;
    }

    public String getSecondaryReading() {
        return secondaryReading;
    }

    public void setSecondaryReading(String secondaryReading) {
        this.secondaryReading = secondaryReading;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Set<Sentence> getSentences() {
        return sentences;
    }

    public Set<KanjiVocabulary> getKanji() {
        return kanji;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vocabulary that = (Vocabulary) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Vocabulary - Meaning: " + meaning + ", Ideogram: " + ideogram + " Type: " + wordType;
    }
}
