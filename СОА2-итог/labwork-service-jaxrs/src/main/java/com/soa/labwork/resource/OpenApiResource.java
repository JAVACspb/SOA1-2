package com.soa.labwork.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.StreamingOutput;

import java.io.IOException;
import java.io.InputStream;

@Path("/openapi.yaml")
public class OpenApiResource {

    @GET
    @Produces("application/yaml")
    public Response getOpenApiSpec() {
        
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("openapi.yaml");
        
        if (inputStream == null) {
            
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("OpenAPI specification not found")
                    .build();
        }
        
        StreamingOutput output = outputStream -> {
            try {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
            } finally {
                inputStream.close();
            }
        };
        
        return Response.ok(output)
                .type("application/yaml")
                .build();
    }
}
