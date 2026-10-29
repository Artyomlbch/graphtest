package com.example.graphdemo.misc;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Этап 4: зависит от Environment, у которого нет определения бина.
 * Приложение должно стартовать, а бин — оказаться одиноким.
 */
@Component
public class EnvironmentInfo {

    private final Environment environment;

    public EnvironmentInfo(Environment environment) {
        this.environment = environment;
    }
}
