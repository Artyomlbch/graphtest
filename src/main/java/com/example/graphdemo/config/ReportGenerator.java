package com.example.graphdemo.config;

import com.example.graphdemo.orders.OrderRepository;

public class ReportGenerator {

    private final OrderRepository orderRepository;

    public ReportGenerator(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
}
