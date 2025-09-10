package com.limetary.order_service.dto;


import com.limetary.order_service.entity.OrderStatus;

import jakarta.validation.constraints.NotNull;

public class OrderStatusUpdateDTO {

    @NotNull
    private OrderStatus status;

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}