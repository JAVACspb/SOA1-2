package com.soa.labwork.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.Set;

@Provider  
public class BadRequestExceptionMapper implements ExceptionMapper<BadRequestException> {

    @Override
    public Response toResponse(BadRequestException exception) {
        
        String message = exception.getMessage();
        
        Throwable cause = exception.getCause();
        if (cause instanceof ConstraintViolationException) {
            message = extractValidationMessage((ConstraintViolationException) cause);
        }
        
        if (message == null || message.trim().isEmpty()) {
            message = "Некорректный запрос. Данные нарушают ограничения целостности.";
        }
        
        ErrorResponse errorResponse = new ErrorResponse("400", message);
        
        return Response.status(Response.Status.BAD_REQUEST)  
                .entity(errorResponse)  
                .type(MediaType.APPLICATION_XML)  
                .build();
    }

    private String extractValidationMessage(ConstraintViolationException exception) {
        Set<ConstraintViolation<?>> violations = exception.getConstraintViolations();
        
        if (violations == null || violations.isEmpty()) {
            return "Ошибка валидации данных";
        }
        
        StringBuilder message = new StringBuilder();
        
        for (ConstraintViolation<?> violation : violations) {
            if (message.length() > 0) {
                message.append("; ");
            }
            message.append(violation.getMessage());  
        }
        
        return message.toString();
    }
}
