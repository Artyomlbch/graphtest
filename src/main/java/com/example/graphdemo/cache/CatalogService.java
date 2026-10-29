package com.example.graphdemo.cache;

import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Service;

/**
 * Этап 5: cacheWarmer создаётся раньше, но не внедряется.
 * Ребро catalogService → cacheWarmer — пунктир DEPENDS_ON.
 */
@Service
@DependsOn("cacheWarmer")
public class CatalogService {
}
