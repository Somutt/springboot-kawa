package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.KanjiRadicalDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.KanjiRadical;
import dev.samuel.kaniwani.entities.Radical;
import dev.samuel.kaniwani.repositories.KanjiRadicalRepository;
import dev.samuel.kaniwani.repositories.KanjiRepository;
import dev.samuel.kaniwani.repositories.RadicalRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class KanjiRadicalService {
    private final KanjiRadicalRepository repository;
    private final KanjiRepository kanjiRepository;
    private final RadicalRepository radicalRepository;

    public KanjiRadicalService(KanjiRadicalRepository repository,
                               KanjiRepository kanjiRepository,
                               RadicalRepository radicalRepository) {
        this.repository = repository;
        this.kanjiRepository = kanjiRepository;
        this.radicalRepository = radicalRepository;
    }

    public void attach(String kanjiId, KanjiRadicalDTO dtos) {
        Kanji kanji = kanjiRepository.findById(UUID.fromString(kanjiId)).orElse(null);
        for (UUID id : dtos.radicalId()) {
            Radical radical = radicalRepository.findById(id).orElse(null);
            if (radical == null) {
                continue;
            }
            KanjiRadical kanjiRadical = repository.save(new KanjiRadical(kanji, radical));
            assert kanji != null;
            kanji.getRadicals().add(kanjiRadical);
            radical.getKanji().add(kanjiRadical);
        }
    }
}
