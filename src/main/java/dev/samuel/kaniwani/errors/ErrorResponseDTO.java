package dev.samuel.kaniwani.errors;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponseDTO(Integer status, String message, List<ErrorDescription> fieldErrors) {

    public static ErrorResponseDTO unprocessableEntity(String message, List<ErrorDescription> fieldErrors) {
        return new ErrorResponseDTO(HttpStatus.UNPROCESSABLE_ENTITY.value(), message, fieldErrors);
    }

    public static ErrorResponseDTO notFound(String message) {
        return new ErrorResponseDTO(HttpStatus.NOT_FOUND.value(), message, null);
    }

    public static ErrorResponseDTO badRequest(String message) {
        return new ErrorResponseDTO(HttpStatus.BAD_REQUEST.value(), message, null);
    }

    public static ErrorResponseDTO methodNotAllowed(String message) {
        return new ErrorResponseDTO(HttpStatus.METHOD_NOT_ALLOWED.value(), message, null);
    }

    public static ErrorResponseDTO conflict(String message) {
        return new ErrorResponseDTO(HttpStatus.CONFLICT.value(), message, null);
    }
}