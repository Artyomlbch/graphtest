package com.example.graphdemo.architecture;

import com.example.graphdemo.billing.BillingService;
import com.example.graphdemo.cache.CatalogService;
import com.example.graphdemo.notify.MetricsRegistry;
import com.example.graphdemo.notify.NotificationService;
import com.example.graphdemo.orders.AuditLog;
import com.example.graphdemo.orders.OrderService;
import com.example.graphdemo.orders.ReportExporter;
import com.example.graphdemo.usecase.PlaceOrderUseCase;
import org.springframework.stereotype.Service;

@Service
public class CheckoutFacade {

    private final OrderService orderService;
    private final BillingService billingService;
    private final NotificationService notificationService;
    private final CatalogService catalogService;
    private final ReportExporter reportExporter;
    private final MetricsRegistry metricsRegistry;
    private final AuditLog auditLog;
    private final PlaceOrderUseCase placeOrderUseCase;

    public CheckoutFacade(OrderService orderService, BillingService billingService,
                          NotificationService notificationService, CatalogService catalogService,
                          ReportExporter reportExporter, MetricsRegistry metricsRegistry, AuditLog auditLog,
                          PlaceOrderUseCase placeOrderUseCase) {
        this.orderService = orderService;
        this.billingService = billingService;
        this.notificationService = notificationService;
        this.catalogService = catalogService;
        this.reportExporter = reportExporter;
        this.metricsRegistry = metricsRegistry;
        this.auditLog = auditLog;
        this.placeOrderUseCase = placeOrderUseCase;
    }
}
