package com.example.graphdemo.orders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * Этап 4: из-за @Async Spring оборачивает бин CGLIB-прокси.
 * В графе должен быть класс ReportExporter (без $$), стереотип SERVICE
 * и ребро reportExporter → auditLog с типом FIELD.
 */
@Service
public class ReportExporter {

    @Autowired
    private AuditLog auditLog;

    @Async
    public void export() {
    }
}
