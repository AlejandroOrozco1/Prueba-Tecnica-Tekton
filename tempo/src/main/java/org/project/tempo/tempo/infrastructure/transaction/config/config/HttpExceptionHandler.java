package org.project.tempo.tempo.infrastructure.transaction.config.config;

import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.project.tempo.tempo.domain.transaction.exception.FoundException;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Hidden
@RestControllerAdvice
public class HttpExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err ->
                fieldErrors.put(((FieldError) err).getField(), err.getDefaultMessage())
        );
        return ResponseEntity.status(400).body(new ApiResponse(400, fieldErrors));
    }

    @ExceptionHandler(FoundException.class)
    public ResponseEntity<Object> handleConflict(FoundException ex) {
        return ResponseEntity.status(ex.getCode()).body(new ApiResponse(ex.getCode(), ex.getMessage()));
    }

    @ExceptionHandler(InternalError.class)
    public ResponseEntity<Object> handleInternalError(InternalError ex) {
        return ResponseEntity.status(500).body(new ApiResponse(500, ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception ex) {
        log.error("Error inesperado: {}", ex.getMessage(), ex);
        return ResponseEntity.status(500).body(new ApiResponse(500, "Ocurrió un error inesperado"));
    }
}
