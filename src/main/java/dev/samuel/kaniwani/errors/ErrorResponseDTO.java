package dev.samuel.kaniwani.errors;

import org.springframework.http.HttpStatus;

import java.util.List;

public class ErrorResponseDTO {
    private Integer status;
    private String message;
    private List<ErrorDescription> fieldErrors;

    private ErrorResponseDTO(Integer status, String message) {}

    private ErrorResponseDTO(Integer status, String message, List<ErrorDescription> fieldErrors) {}

    public static ErrorResponseDTO unprocessableEntity(String message, List<ErrorDescription> fieldErrors) {
        return new ErrorResponseDTO(HttpStatus.UNPROCESSABLE_ENTITY.value(), message, fieldErrors);
    }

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
