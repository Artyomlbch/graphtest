package com.example.graphdemo.config;

import com.example.graphdemo.orders.OrderRepository;
import com.example.graphdemotools.ExternalHelper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Этап 4: стереотип CONFIGURATION, хотя Spring подменил класс наследником.
 * Этап 5: reportGenerator → orderRepository — FACTORY_METHOD,
 * reportGenerator → reportingConfig — пунктир DECLARED_IN.
 */
@Configuration
public class ReportingConfig {

    @Bean
    public ReportGenerator reportGenerator(OrderRepository orderRepository) {
        return new ReportGenerator(orderRepository);
    }

    /**
     * Этап 4: класс лежит в пакете com.example.graphdemotools. Имя похоже на пакет
     * приложения com.example.graphdemo, но это другой пакет, поэтому бин системный.
     */
    @Bean
    public ExternalHelper externalHelper() {
        return new ExternalHelper();
    }
}
