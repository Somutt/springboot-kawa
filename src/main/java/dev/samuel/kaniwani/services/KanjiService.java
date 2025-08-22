package dev.samuel.kaniwani.services;

import dev.samuel.kaniwani.controllers.dtos.KanjiDTO;
import dev.samuel.kaniwani.controllers.utils.KanjiUtils;
import dev.samuel.kaniwani.entities.Kanji;
import dev.samuel.kaniwani.repositories.KanjiRepository;
import dev.samuel.kaniwani.services.mappers.KanjiMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class KanjiService {
    private final KanjiRepository repository;
    private final KanjiMapper mapper;
    private final KanjiUtils utils;

    public KanjiService(KanjiRepository repository, KanjiMapper mapper, KanjiUtils utils) {
        this.repository = repository;
        this.mapper = mapper;
        this.utils = utils;
    }

    public List<KanjiDTO> findAll() {
        List<Kanji> kanji = repository.findAll();
        return kanji.stream().map(mapper::toDTO).toList();
    }

    public KanjiDTO findById(String id) {
        UUID kanjiId = UUID.fromString(id);
        Optional<Kanji> kanjiOptional = repository.findById(kanjiId);
        return kanjiOptional.map(mapper::toDTO).orElse(null);
    }

    public KanjiDTO findByIdeogram(String ideogram) {
        Optional<Kanji> kanjiOptional = repository.findByIdeogram(ideogram);
        return kanjiOptional.map(mapper::toDTO).orElse(null);
    }

    public Kanji save(KanjiDTO kanjiDTO) {
        Kanji kanji = mapper.toEntity(kanjiDTO);
        return repository.save(kanji);
    }

    public void delete(String id) {
        UUID kanjiId = UUID.fromString(id);
        repository.deleteById(kanjiId);
    }

    public KanjiDTO update(String id, KanjiDTO kanjiDTO) {
        UUID kanjiId = UUID.fromString(id);
        Optional<Kanji> kanjiOptional = repository.findById(kanjiId);
        if (kanjiOptional.isEmpty()) {
            return null;
        }
        Kanji kanji =  kanjiOptional.get();
        utils.updateKanjiFromDTO(kanji, kanjiDTO);
        return mapper.toDTO(repository.save(kanji));
    }
}
