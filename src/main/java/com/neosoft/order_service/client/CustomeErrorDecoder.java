package com.neosoft.order_service.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.neosoft.order_service.exception.CustomeException;
import com.neosoft.order_service.model.ExceptionResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public class CustomeErrorDecoder implements ErrorDecoder
{
    @Override
    public Exception decode(String s, Response response) {
        log.info("Response message ");
        ObjectMapper mapper = new ObjectMapper();
        log.info("Response url "+ response.request().url());
        log.info("Response message "+ response.request().headers());
        try {
            ExceptionResponse exceptionResponse=mapper.readValue(response.body().asInputStream(),ExceptionResponse.class);
           return new CustomeException(exceptionResponse.getMessage(),exceptionResponse.getErrorCode(),response.status());

        } catch (IOException e) {
            return new CustomeException("Internal Server error","Ingernal server error",response.status());

        }

    }
}
