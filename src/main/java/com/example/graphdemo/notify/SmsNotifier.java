package com.example.graphdemo.notify;

import org.springframework.stereotype.Component;

@Component
public class SmsNotifier implements Notifier {

    @Override
    public void send(String message) {
    }
}
