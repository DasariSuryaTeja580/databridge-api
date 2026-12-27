package com.databridge.databridgeapi.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DataSourceAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleDataSourceAlreadyExists
            (DataSourceAlreadyExistsException exception){
        Map<String, Object> errorResponse=Map.of(
                "status", HttpStatus.CONFLICT.value(),
                "message",exception.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(DataSourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleDataSourceNotFound(DataSourceNotFoundException exception){
        Map<String,Object> errorResponse=Map.of(
                "status",HttpStatus.NOT_FOUND.value(),
                "message",exception.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorResponse);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        Map<String, String> errors=new HashMap<>();
        List<FieldError> fieldErrors=exception.getBindingResult().getFieldErrors() ;
        for(FieldError error:fieldErrors){
            errors.put(error.getField(), error.getDefaultMessage());
        }
        Map<String, Object> errorResponse=Map.of(
                "status", HttpStatus.BAD_REQUEST.value(),
                "message", "Validation failed",
                "errors",errors
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    @ExceptionHandler(ImportJobAlreadyExistsException.class)
    public ResponseEntity<String> handleImportJobAlreadyExists(ImportJobAlreadyExistsException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(DataSourceInactiveException.class)
    public ResponseEntity<String> handleDataSourceInactive(DataSourceInactiveException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(ImportJobNotFoundException.class)
    public ResponseEntity<String> handleJobNotFound(ImportJobNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
