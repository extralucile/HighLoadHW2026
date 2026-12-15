package com.highload.restservice;

import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ShutdownHandler {

    @EventListener
    public void onShutdown(ContextClosedEvent event) {
        System.out.println("Application is shutting down gracefully");
    }
}