package com.databridge.databridgeapi.common.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GlobalExceptionHandlerTest {
    @Test
    void handleDataSourceAlreadyExistsShouldReturn409() {

        GlobalExceptionHandler handler = new GlobalExceptionHandler();

        DataSourceAlreadyExistsException exception =
                new DataSourceAlreadyExistsException("Data source already exists");

        ResponseEntity<Map<String, Object>> response =
                handler.handleDataSourceAlreadyExists(exception);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());

        assertEquals("Data source already exists",
                response.getBody().get("message"));
    }
    @Test
    void handleDataSourceNotFoundShouldReturn404(){
        GlobalExceptionHandler handler=new GlobalExceptionHandler();

        DataSourceNotFoundException exception=new DataSourceNotFoundException
                ("Data source not found with id: 100");
        ResponseEntity<Map<String, Object>> response=
                handler.handleDataSourceNotFound(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());

        assertEquals("Data source not found with id: 100",
                            response.getBody().get("message"));

    }
    @Test
    void handleMethodArgumentNotValidShouldReturn400AndFieldErrors(){
        GlobalExceptionHandler handler=new GlobalExceptionHandler();

        MethodArgumentNotValidException exception=mock(MethodArgumentNotValidException.class);
        BindingResult bindingResult=mock(BindingResult.class);

        FieldError nameError =
                new FieldError("request", "name", "Name is required");

        FieldError sourceCodeError =
                new FieldError("request", "sourceCode", "Source code is required");

        List<FieldError> fieldErrors=List.of(nameError, sourceCodeError);

        when(exception.getBindingResult()).thenReturn(bindingResult);

        when(bindingResult.getFieldErrors()).thenReturn(fieldErrors);

        ResponseEntity<Map<String, Object>> response=handler.
                handleMethodArgumentNotValidException(exception);

        assertEquals(HttpStatus.BAD_REQUEST,response.getStatusCode());

        assertEquals("Validation failed", response.getBody().get("message"));

        assertEquals(400,response.getBody().get("status"));

        Map<String, String > errors=(Map<String, String >) response.getBody().get("errors");

        assertEquals("Name is required", errors.get("name"));

        assertEquals("Source code is required", errors.get("sourceCode"));


    }
}
