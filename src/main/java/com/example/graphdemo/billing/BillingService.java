package com.example.graphdemo.billing;

import com.example.graphdemo.orders.OrderRepository;
import org.springframework.stereotype.Service;

/**
 * Этап «Циклы»: модули orders и billing зависят друг от друга.
 * orders → billing: OrderService и ReportController используют BillingService (2 связи).
 * billing → orders: BillingService использует OrderRepository (1 связь).
 * Цикла между бинами нет, а между модулями есть. Как его убрать — в README, раздел «Циклы».
 */
@Service
public class BillingService {

    private final OrderRepository orderRepository;

    public BillingService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public int unpaidOrders() {
        return orderRepository.count();
    }
}
