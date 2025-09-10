package com.limetary.order_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.limetary.order_service.dto.OrderRequestDTO;
import com.limetary.order_service.dto.OrderResponseDTO;
import com.limetary.order_service.dto.OrderStatusUpdateDTO;
import com.limetary.order_service.entity.OrderEntity;
import com.limetary.order_service.exception.OrderServiceException;
import com.limetary.order_service.queue.InMemoryOrderQueue;
import com.limetary.order_service.repository.OrderRepository;
import com.limetary.order_service.util.OrderMapper;

@Service
public class OrderServiceImpl implements OrderService {

	private final OrderRepository repository;
	private final InMemoryOrderQueue inMemoryQueue;
	

	@Autowired
	public OrderServiceImpl(OrderRepository repository, InMemoryOrderQueue inMemoryQueue) {
		this.repository = repository;
		this.inMemoryQueue = inMemoryQueue;
	}
	
	

	@Override
	@Transactional
	public OrderResponseDTO placeOrder(OrderRequestDTO request) {
		OrderEntity entity = OrderMapper.toEntity(request);
		OrderEntity saved = repository.save(entity);
		
	    inMemoryQueue.enqueue(saved.getId());
		
		return OrderMapper.toDto(saved);
	}

	@Override
	public Page<OrderResponseDTO> getAllOrders(Pageable pageable) {
		return repository.findAll(pageable).map(OrderMapper::toDto);
	}

	@Override
	public OrderResponseDTO getOrderById(Long id) throws OrderServiceException {
		OrderEntity entity = repository.findById(id)
				.orElseThrow(() -> new OrderServiceException("Order not found with id " + id));
		return OrderMapper.toDto(entity);
	}

	@Override
	@Transactional
	public OrderResponseDTO updateOrderStatus(Long id, OrderStatusUpdateDTO dto) throws OrderServiceException {
		OrderEntity entity = repository.findById(id)
				.orElseThrow(() -> new OrderServiceException("Order not found with id " + id));
		entity.setStatus(dto.getStatus());
		OrderEntity updated = repository.save(entity);
		return OrderMapper.toDto(updated);
	}

}
