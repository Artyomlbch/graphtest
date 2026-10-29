package com.example.graphdemo.orders;

import com.example.graphdemo.billing.BillingService;
import com.example.graphdemo.misc.RequestContext;
import org.springframework.web.bind.annotation.RestController;

/**
 * Второй контроллер, который тоже зависит от OrderService.
 * Этап 3: при фильтре по стереотипу @Controller граф должен нарисоваться без ошибок.
 * До исправления orderService приходил в ответе дважды, и vis-network падал.
 */
@RestController
public class ReportController {

    private final OrderService orderService;
    private final RequestContext requestContext;
    private final BillingService billingService;

    public ReportController(OrderService orderService, RequestContext requestContext,
                            BillingService billingService) {
        this.orderService = orderService;
        this.requestContext = requestContext;
        this.billingService = billingService;
    }
}
