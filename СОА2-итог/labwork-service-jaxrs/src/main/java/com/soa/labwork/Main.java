package com.soa.labwork;

import com.soa.labwork.config.DependencyInjectionBinder;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;

public class Main {

    public static final String BASE_URI = "http://localhost:8080/api";

    public static void main(String[] args) {
        try {
            
            ResourceConfig config = new ResourceConfig();
            config.packages("com.soa.labwork");  
            
            config.register(new DependencyInjectionBinder());
            
            final HttpServer server = GrizzlyHttpServerFactory.createHttpServer(
                    URI.create(BASE_URI),
                    config
            );
            
            System.out.println("=========================================");
            System.out.println("LabWork Service JAX-RS запущен!");
            System.out.println("API доступен по адресу: " + BASE_URI);
            System.out.println("Swagger UI: http://localhost:8080/api/");
            System.out.println("=========================================");
            System.out.println("Нажмите Enter для остановки сервера...");
            
            System.in.read();
            
            server.shutdown();
            
        } catch (IOException e) {
            System.err.println("Ошибка при запуске сервера: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
