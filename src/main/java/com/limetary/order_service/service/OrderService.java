package com.limetary.order_service.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.limetary.order_service.dto.OrderRequestDTO;
import com.limetary.order_service.dto.OrderResponseDTO;
import com.limetary.order_service.dto.OrderStatusUpdateDTO;
import com.limetary.order_service.exception.OrderServiceException;

public interface OrderService {

    OrderResponseDTO placeOrder(OrderRequestDTO request);

    Page<OrderResponseDTO> getAllOrders(Pageable pageable);

    OrderResponseDTO getOrderById(Long id) throws OrderServiceException;

    OrderResponseDTO updateOrderStatus(Long id, OrderStatusUpdateDTO dto) throws OrderServiceException;
}