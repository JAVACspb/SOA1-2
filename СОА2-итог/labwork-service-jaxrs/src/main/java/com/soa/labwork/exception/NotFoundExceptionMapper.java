package com.soa.labwork.exception;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider  
public class NotFoundExceptionMapper implements ExceptionMapper<NotFoundException> {

    @Override
    public Response toResponse(NotFoundException exception) {
        
        String message = exception.getMessage();
        
        if (message == null || message.trim().isEmpty()) {
            message = "Ресурс не найден";
        }
        
        ErrorResponse errorResponse = new ErrorResponse("404", message);
        
        return Response.status(Response.Status.NOT_FOUND)  
                .entity(errorResponse)  
                .type(MediaType.APPLICATION_XML)  
                .build();
    }
}
