package com.limetary.order_service.queue;

import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class InMemoryOrderQueue {

    private final BlockingQueue<Long> queue = new LinkedBlockingQueue<>();

    public void enqueue(Long orderId) {
        queue.offer(orderId);
    }

    // Poll an orderId from queue
    public Long poll() {
        return queue.poll();
    }
}
