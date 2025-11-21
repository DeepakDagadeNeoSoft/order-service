package com.neosoft.order_service.exception;


import com.neosoft.order_service.model.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ResponseEntityEntityHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(CustomeException.class)
    public ResponseEntity<ExceptionResponse> handleCustomeExceptionException(CustomeException ex) {
        ExceptionResponse response = ExceptionResponse.builder()
                .errorCode(ex.getErrorCode())
                .message(ex.getMessage())
                .build();

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}
