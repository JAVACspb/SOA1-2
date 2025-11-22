package com.soa.bars;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication(scanBasePackages = "com.soa.bars")
@org.springframework.context.annotation.Import({com.soa.bars.config.WebConfig.class, com.soa.bars.config.AppConfig.class})
public class Main extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        System.out.println("=========================================");
        System.out.println("Bars Service Spring MVC запущен!");
        System.out.println("API доступен по адресу: http://localhost:8081/bars");
        System.out.println("Swagger UI: http://localhost:8081/bars");
        System.out.println("=========================================");
    }
}
