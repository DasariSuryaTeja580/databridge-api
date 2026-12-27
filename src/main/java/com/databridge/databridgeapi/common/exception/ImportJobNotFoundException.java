package com.databridge.databridgeapi.common.exception;

public class ImportJobNotFoundException extends RuntimeException{
    public ImportJobNotFoundException(String message){
        super(message);
    }
}
