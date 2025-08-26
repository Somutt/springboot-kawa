package dev.samuel.kaniwani.errors;

import dev.samuel.kaniwani.errors.exceptions.AttachResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.List;

@RestControllerAdvice
public class ExceptionsHandler {

    //Request JSON lacking fields or out of validation
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErrorResponseDTO handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getFieldErrors();
        List<ErrorDescription> errors = fieldErrors.stream().map(
                fe -> new ErrorDescription(fe.getField(), fe.getDefaultMessage())).toList();
        return ErrorResponseDTO.unprocessableEntity("Request validation failed", errors);
    }

    //Illegal URI argument
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handleIllegalArgument(IllegalArgumentException e) {
        return ErrorResponseDTO.badRequest(e.getMessage());
    }

    //Body without JSON or unexpected format
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handleHttpMessageNotReadable() {
        return ErrorResponseDTO.badRequest("Body is missing or in unexpected format");
    }

    //Non-implemented methods response
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public ErrorResponseDTO handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException e) {
        return ErrorResponseDTO.methodNotAllowed("HTTP Method not supported for this request");
    }

    //Handles resource not found when attaching or detaching n:n tables
    @ExceptionHandler(AttachResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponseDTO handleAttachResourceNotFound(AttachResourceNotFoundException e) {
        return ErrorResponseDTO.notFound(e.getMessage());
    }
}
