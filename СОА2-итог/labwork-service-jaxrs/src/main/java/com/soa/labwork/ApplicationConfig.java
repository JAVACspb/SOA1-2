package com.soa.labwork;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import org.glassfish.jersey.server.ServerProperties;

import java.util.HashMap;
import java.util.Map;

@ApplicationPath("/api")  
public class ApplicationConfig extends Application {

    @Override
    public Map<String, Object> getProperties() {
        Map<String, Object> properties = new HashMap<>();
        
        properties.put(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, false);
        
        properties.put(ServerProperties.BV_DISABLE_VALIDATE_ON_EXECUTABLE_OVERRIDE_CHECK, true);
        
        return properties;
    }
    
}
