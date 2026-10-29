package com.example.graphdemo.notify;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * Этап 4: @Async и интерфейс — Spring может обернуть бин JDK-прокси.
 * В графе должен быть класс EmailNotifier, стереотип SERVICE, пользовательский бин.
 */
@Service
public class EmailNotifier implements Notifier {

    @Async
    @Override
    public void send(String message) {
    }
}
