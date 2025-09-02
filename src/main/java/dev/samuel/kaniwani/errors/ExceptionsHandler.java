package dev.samuel.kaniwani.errors;

import dev.samuel.kaniwani.errors.exceptions.AttachResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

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

    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponseDTO handleNoHandlerFound(NoHandlerFoundException e) {
        return ErrorResponseDTO.notFound("No handler found for " + e.getHttpMethod() + " " + e.getRequestURL());
    }

    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handleHttpMediaTypeNotAcceptable(HttpMediaTypeNotAcceptableException e) {
        return ErrorResponseDTO.badRequest("Acceptable Mime type: " + MediaType.APPLICATION_JSON_VALUE + "; " + e.getMessage());
    }

    //Invalid content type parameter ex:'text/plain' instead of 'application/json'
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ErrorResponseDTO handleHttpMediaTypeNotSupported(HttpMediaTypeNotSupportedException e) {
        return ErrorResponseDTO.badRequest("Unsupported Media Type: " + e.getContentType());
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
    public ErrorResponseDTO handleHttpRequestMethodNotSupported() {
        return ErrorResponseDTO.methodNotAllowed("HTTP Method not supported for this request");
    }

    //Handles missing mandatory query or form parameter. ex: ?id=
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handleMissingServletRequestParameter(MissingServletRequestParameterException e) {
        return ErrorResponseDTO.badRequest("Missing required request parameter: " + e.getParameterName());
    }

    //Handles missing mandatory path variable (@PathVariable)
    @ExceptionHandler(MissingPathVariableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDTO handleMissingPathVariable(MissingPathVariableException e) {
        return ErrorResponseDTO.badRequest("Missing path variable: " + e.getVariableName());
    }

    //Handles data integrity violation on database
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponseDTO handleDataIntegrityViolation() {
        return ErrorResponseDTO.conflict("Data integrity violation");
    }

    //Handles resource not found when attaching or detaching n:n tables
    @ExceptionHandler(AttachResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponseDTO handleAttachResourceNotFound(AttachResourceNotFoundException e) {
        return ErrorResponseDTO.notFound(e.getMessage());
    }
}
