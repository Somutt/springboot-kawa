package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.KanjiVocabularyDTO;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.entities.KanjiVocabulary;
import dev.samuel.kaniwani.entities.Vocabulary;
import dev.samuel.kaniwani.errors.exceptions.AttachResourceNotFoundException;
import dev.samuel.kaniwani.repositories.KanjiRepository;
import dev.samuel.kaniwani.repositories.KanjiVocabularyRepository;
import dev.samuel.kaniwani.repositories.VocabularyRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class KanjiVocabularyService {
    private final KanjiVocabularyRepository repository;
    private final KanjiRepository kanjiRepository;
    private final VocabularyRepository vocabularyRepository;

    public KanjiVocabularyService(KanjiVocabularyRepository repository,
                                  KanjiRepository kanjiRepository,
                                  VocabularyRepository vocabularyRepository) {
        this.repository = repository;
        this.kanjiRepository = kanjiRepository;
        this.vocabularyRepository = vocabularyRepository;
    }

    public void attach(String vocabularyId, KanjiVocabularyDTO dto) {
        Vocabulary vocabulary = vocabularyRepository.findById(UUID.fromString(vocabularyId)).orElse(null);
        if (vocabulary == null) {
            throw new AttachResourceNotFoundException("Vocabulary not found");
        }
        for (UUID id : dto.kanjiId()) {
            Kanji kanji = kanjiRepository.findById(id).orElse(null);
            if (kanji == null) {
                throw new AttachResourceNotFoundException("Kanji not found");
            }
            KanjiVocabulary kanjiVocabulary = repository.save(new KanjiVocabulary(kanji, vocabulary));
            kanji.getVocabularies().add(kanjiVocabulary);
            vocabulary.getKanji().add(kanjiVocabulary);
        }
    }

    public void detach(String vocabularyId, KanjiVocabularyDTO dto) {
        Vocabulary vocabulary = vocabularyRepository.findById(UUID.fromString(vocabularyId)).orElse(null);
        if (vocabulary == null) {
            throw new AttachResourceNotFoundException("Vocabulary not found");
        }
        for (UUID id : dto.kanjiId()) {
            Kanji kanji = kanjiRepository.findById(id).orElse(null);
            if (kanji == null) {
                throw new AttachResourceNotFoundException("Kanji not found");
            }
            KanjiVocabulary aux = new KanjiVocabulary(kanji, vocabulary);
            Optional<KanjiVocabulary> kanjiVocabulary = repository.findById(aux.getId());
            if (kanjiVocabulary.isEmpty()) {
                throw new AttachResourceNotFoundException("Kanji and Vocabulary relation non-existent");
            }
            kanji.getVocabularies().remove(kanjiVocabulary.get());
            vocabulary.getKanji().remove(kanjiVocabulary.get());
            repository.deleteById(kanjiVocabulary.get().getId());
        }
    }
}
