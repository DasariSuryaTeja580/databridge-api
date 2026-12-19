package com.databridge.databridgeapi.common.exception;

import javax.xml.crypto.Data;

public class DataSourceNotFoundException extends RuntimeException{
    public DataSourceNotFoundException(String message){
        super(message);
    }
}
