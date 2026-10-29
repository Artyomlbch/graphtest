package com.example.graphdemo.orders;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final OrderService orderService;
    private final ReportExporter reportExporter;

    public OrderController(OrderService orderService, ReportExporter reportExporter) {
        this.orderService = orderService;
        this.reportExporter = reportExporter;
    }

    @GetMapping("/orders")
    public String orders() {
        return orderService.describe();
    }
}
