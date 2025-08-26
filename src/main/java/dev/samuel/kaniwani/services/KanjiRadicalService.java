package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.KanjiRadicalDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.KanjiRadical;
import dev.samuel.kaniwani.entities.Radical;
import dev.samuel.kaniwani.errors.exceptions.AttachResourceNotFoundException;
import dev.samuel.kaniwani.repositories.KanjiRadicalRepository;
import dev.samuel.kaniwani.repositories.KanjiRepository;
import dev.samuel.kaniwani.repositories.RadicalRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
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

    public void attach(String kanjiId, KanjiRadicalDTO dto) {
        Kanji kanji = kanjiRepository.findById(UUID.fromString(kanjiId)).orElse(null);
        if (kanji == null) {
            throw new AttachResourceNotFoundException("Kanji not found");
        }
        for (UUID id : dto.radicalId()) {
            Radical radical = radicalRepository.findById(id).orElse(null);
            if (radical == null) {
                throw new AttachResourceNotFoundException("Radical not found");
            }
            KanjiRadical kanjiRadical = repository.save(new KanjiRadical(kanji, radical));
            kanji.getRadicals().add(kanjiRadical);
            radical.getKanji().add(kanjiRadical);
        }
    }

    public void detach(String kanjiId, KanjiRadicalDTO dto) {
        Kanji kanji = kanjiRepository.findById(UUID.fromString(kanjiId)).orElse(null);
        if (kanji == null) {
            throw new AttachResourceNotFoundException("Kanji not found");
        }
        for (UUID id : dto.radicalId()) {
            Radical radical = radicalRepository.findById(id).orElse(null);
            if (radical == null) {
                throw new AttachResourceNotFoundException("Radical not found");
            }
            KanjiRadical aux = new KanjiRadical(kanji, radical);
            Optional<KanjiRadical> kanjiRadical = repository.findById(aux.getId());
            if (kanjiRadical.isEmpty()) {
                throw new AttachResourceNotFoundException("Kanji and Radical relation non-existent");
            }
            kanji.getRadicals().remove(kanjiRadical.get());
            radical.getKanji().remove(kanjiRadical.get());
            repository.deleteById(kanjiRadical.get().getId());
        }
    }
}
