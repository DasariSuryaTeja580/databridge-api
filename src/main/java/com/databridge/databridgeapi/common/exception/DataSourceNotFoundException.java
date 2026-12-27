package com.databridge.databridgeapi.common.exception;


public class DataSourceNotFoundException extends RuntimeException{
    public DataSourceNotFoundException(String message){
        super(message);
    }
}
