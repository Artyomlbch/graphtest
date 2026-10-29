package com.example.graphdemo.notify;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Этап 5:
 * - список с wildcard в конструкторе: рёбра к emailNotifier и smsNotifier — CONSTRUCTOR;
 * - метод с @Autowired и любым именем: ребро к metricsRegistry — SETTER.
 */
@Service
public class NotificationService {

    private final List<? extends Notifier> notifiers;
    private MetricsRegistry metricsRegistry;

    public NotificationService(List<? extends Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    @Autowired
    void configure(MetricsRegistry metricsRegistry) {
        this.metricsRegistry = metricsRegistry;
    }
}
