package com.databridge.databridgeapi.common.exception;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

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
}
