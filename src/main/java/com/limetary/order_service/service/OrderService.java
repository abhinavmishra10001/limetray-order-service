package com.limetary.order_service.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.limetary.order_service.dto.OrderRequestDTO;
import com.limetary.order_service.dto.OrderResponseDTO;
import com.limetary.order_service.dto.OrderStatusUpdateDTO;
import com.limetary.order_service.exception.OrderServiceException;

public interface OrderService {

    // Place a new order
    OrderResponseDTO placeOrder(OrderRequestDTO request);

    // Get all orders with pagination
    Page<OrderResponseDTO> getAllOrders(Pageable pageable);

    // Get single order by ID
    OrderResponseDTO getOrderById(Long id) throws OrderServiceException;

    // Update order status manually
    OrderResponseDTO updateOrderStatus(Long id, OrderStatusUpdateDTO dto) throws OrderServiceException;
}