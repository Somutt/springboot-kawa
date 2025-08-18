package dev.samuel.kaniwani.services.mappers;

import dev.samuel.kaniwani.controllers.dtos.LevelDTO;
import dev.samuel.kaniwani.entities.Level;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LevelMapper {
    Level toEntity(LevelDTO levelDTO);
    LevelDTO toDto(Level level);
}
