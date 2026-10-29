package com.example.graphdemo.handlers;

import com.example.graphdemo.orders.AuditLog;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseHandler {

    @Autowired
    protected AuditLog auditLog;
}
