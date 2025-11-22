package com.soa.labwork.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider  
public class InternalServerExceptionMapper implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {
        
        System.err.println("=========================================");
        System.err.println("Internal Server Error!");
        System.err.println("Exception type: " + exception.getClass().getName());
        System.err.println("Message: " + exception.getMessage());
        System.err.println("=========================================");
        exception.printStackTrace();
        System.err.println("=========================================");
        
        String message = "Внутренняя ошибка сервера: " + exception.getClass().getSimpleName();
        if (exception.getMessage() != null) {
            message += " - " + exception.getMessage();
        }
        
        ErrorResponse errorResponse = new ErrorResponse("500", message);
        
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)  
                .entity(errorResponse)  
                .type(MediaType.APPLICATION_XML)  
                .build();
    }
}
