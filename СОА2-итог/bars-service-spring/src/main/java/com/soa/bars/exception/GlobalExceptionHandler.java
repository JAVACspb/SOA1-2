package com.soa.bars.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

@ControllerAdvice  
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<ErrorResponse> handleHttpClientErrorException(HttpClientErrorException e) {
        
        HttpStatus status = (HttpStatus) e.getStatusCode();
        
        String message = e.getMessage();
        if (message == null || message.trim().isEmpty()) {
            message = "Ошибка при вызове первого сервиса";
        }
        
        ErrorResponse errorResponse = new ErrorResponse(
                String.valueOf(status.value()),
                message
        );
        
        return ResponseEntity.status(status)
                .contentType(MediaType.APPLICATION_XML)
                .body(errorResponse);
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<ErrorResponse> handleRestClientException(RestClientException e) {
        
        String message = e.getMessage();
        if (message == null || message.trim().isEmpty()) {
            message = "Ошибка при вызове первого сервиса";
        }
        
        ErrorResponse errorResponse = new ErrorResponse("500", message);
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_XML)
                .body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception e) {
        
        System.err.println("Internal Server Error: " + e.getMessage());
        e.printStackTrace();
        
        ErrorResponse errorResponse = new ErrorResponse("500", "Внутренняя ошибка сервера");
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_XML)
                .body(errorResponse);
    }
}
