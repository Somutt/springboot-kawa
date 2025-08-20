package dev.samuel.kaniwani.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Kanji {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String ideogram;
    @Column(nullable = false)
    private String meaning;
    @Column(nullable = false)
    private String reading;
    private String onyomi;
    private String kunyomi;
    private String secondaries;

    @ManyToOne
    @JoinColumn(name = "level_id")
    private Level level;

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

    public String getReading() {
        return reading;
    }

    public void setReading(String reading) {
        this.reading = reading;
    }

    public String getOnyomi() {
        return onyomi;
    }

    public void setOnyomi(String onyomi) {
        this.onyomi = onyomi;
    }

    public String getKunyomi() {
        return kunyomi;
    }

    public void setKunyomi(String kunyomi) {
        this.kunyomi = kunyomi;
    }

    public String getSecondaries() {
        return secondaries;
    }

    public void setSecondaries(String secondaries) {
        this.secondaries = secondaries;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}
