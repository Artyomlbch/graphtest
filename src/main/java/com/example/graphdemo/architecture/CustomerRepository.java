package com.example.graphdemo.architecture;

import com.example.graphdemo.notify.NotificationService;
import com.example.graphdemo.orders.OrderRepository;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepository {

    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public CustomerRepository(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }
}
