package com.databridge.databridgeapi.common.exception;

public class ImportJobAlreadyExistsException extends RuntimeException{
    public ImportJobAlreadyExistsException(String message){
        super(message);
    }
}
