package dev.samuel.kaniwani.controllers.utils;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

public class URIUtils {
    public static URI createHeaderLocation(UUID id) {
        return ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
    }

    public static URI createHeaderLocationByNumber(Integer number) {
        String levelNumber = String.valueOf(number);
        return ServletUriComponentsBuilder.fromCurrentRequest().path("/{number}").buildAndExpand(levelNumber).toUri();
    }

    public static URI createHeaderLocationByIdeogram(String ideogram) {
        return ServletUriComponentsBuilder.fromCurrentRequest().path("/{ideogram}").buildAndExpand(ideogram).toUri();
    }
}
