package com.example.graphdemo.handlers;

import org.springframework.stereotype.Component;

/**
 * Этап 5: поле auditLog объявлено в родителе.
 * Ребро paymentHandler → auditLog должно быть FIELD.
 */
@Component
public class PaymentHandler extends BaseHandler {
}
