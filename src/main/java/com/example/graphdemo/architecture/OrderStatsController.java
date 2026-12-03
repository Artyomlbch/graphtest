package com.example.graphdemo.architecture;

import com.example.graphdemo.orders.OrderRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderStatsController {

    private final OrderRepository orderRepository;

    public OrderStatsController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping("/orders/stats")
    public String stats() {
        return "Orders: " + orderRepository.count();
    }
}
