package com.neosoft.order_service.exception;

import lombok.Data;

@Data
public class CustomeException extends RuntimeException{
    private int status;
    private String errorCode;

    public CustomeException(String message,String errorCode,int status) {
        super(message);
        this.status = status;
        this.errorCode = errorCode;
    }
}
