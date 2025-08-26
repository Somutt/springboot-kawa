package dev.samuel.kaniwani.errors;

import org.springframework.http.HttpStatus;

public record ErrorResponseDTO(Integer status, String message) {

    public static ErrorResponseDTO notFound(String message) {
        return new ErrorResponseDTO(HttpStatus.NOT_FOUND.value(), message);
    }

    public static ErrorResponseDTO badRequest(String message) {
        return new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), message);
    }

    public static ErrorResponseDTO methodNotAllowed(String message) {
        return new ErrorResponseDTO(HttpStatus.METHOD_NOT_ALLOWED.value(), message);
    }
}
