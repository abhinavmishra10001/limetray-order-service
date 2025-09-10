package com.limetary.order_service.queue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.limetary.order_service.entity.OrderStatus;
import com.limetary.order_service.repository.OrderRepository;

@Component
public class OrderConsumer {

    private final InMemoryOrderQueue queue;
    private final OrderRepository repository;

    @Autowired
    public OrderConsumer(InMemoryOrderQueue queue, OrderRepository repository) {
        this.queue = queue;
        this.repository = repository;
    }

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void consume() {
        Long orderId;
        while ((orderId = queue.poll()) != null) {
            final Long idToProcess = orderId;
            repository.findById(idToProcess).ifPresent(order -> {
              
                order.setStatus(OrderStatus.PROCESSING);
                repository.save(order);

                order.setStatus(OrderStatus.PROCESSED);
                repository.save(order);

                System.out.println("Processed order: " + idToProcess);
            });
        }
    }
}
