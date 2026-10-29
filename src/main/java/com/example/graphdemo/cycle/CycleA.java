package com.example.graphdemo.cycle;

import com.example.graphdemo.cache.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Циклическая зависимость CycleA ⇄ CycleB через поля. Включается только профилем cycle.
 * Без spring.main.allow-circular-references=true приложение с этим профилем не запустится.
 */
@Component
@Profile("cycle")
public class CycleA {

    @Autowired
    private CycleB cycleB;

    @Autowired
    private CatalogService service;
}
