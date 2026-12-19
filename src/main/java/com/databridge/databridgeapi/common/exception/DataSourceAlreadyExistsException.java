package com.databridge.databridgeapi.common.exception;

public class DataSourceAlreadyExistsException extends RuntimeException{
    public DataSourceAlreadyExistsException(String message){
        super(message);
    }
}
