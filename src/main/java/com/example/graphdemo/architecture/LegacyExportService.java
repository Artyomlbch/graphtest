package com.example.graphdemo.architecture;

import com.example.graphdemo.orders.OrderController;
import org.springframework.stereotype.Service;

@Service
public class LegacyExportService {

    private final OrderController orderController;

    public LegacyExportService(OrderController orderController) {
        this.orderController = orderController;
    }

    public String export() {
        return orderController.orders();
    }
}
