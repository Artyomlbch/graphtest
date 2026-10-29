package com.example.graphdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Демо-приложение для ручной проверки стартера.
 * Что и где проверять — в README.md в корне проекта.
 */
@SpringBootApplication
@EnableAsync
public class GraphDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(GraphDemoApplication.class, args);
    }
}
