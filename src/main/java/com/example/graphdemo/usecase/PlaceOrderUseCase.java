package com.example.graphdemo.usecase;

import com.example.graphdemo.orders.OrderService;

/**
 * Этап 4: помечен только @UseCase, но стереотип должен быть SERVICE.
 */
@UseCase
public class PlaceOrderUseCase {

    private final OrderService orderService;

    public PlaceOrderUseCase(OrderService orderService) {
        this.orderService = orderService;
    }
}
