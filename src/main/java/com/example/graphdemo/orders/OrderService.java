package com.example.graphdemo.orders;

import com.example.graphdemo.billing.BillingService;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final BillingService billingService;

    public OrderService(OrderRepository orderRepository, BillingService billingService) {
        this.orderRepository = orderRepository;
        this.billingService = billingService;
    }

    public String describe() {
        return "Orders: " + orderRepository.count();
    }
}
