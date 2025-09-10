package com.limetary.order_service.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.limetary.order_service.dto.OrderRequestDTO;
import com.limetary.order_service.dto.OrderResponseDTO;
import com.limetary.order_service.dto.OrderStatusUpdateDTO;
import com.limetary.order_service.exception.OrderServiceException;
import com.limetary.order_service.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService service;

	@Autowired
	public OrderController(OrderService service) {
		this.service = service;
	}


	@PostMapping
	public ResponseEntity<OrderResponseDTO> placeOrder(@Valid @RequestBody OrderRequestDTO request) {
		return ResponseEntity.ok(service.placeOrder(request));
	}


	@GetMapping
	public ResponseEntity<Page<OrderResponseDTO>> getAllOrders(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "orderTime") String sortBy,
			@RequestParam(defaultValue = "desc") String direction) {
		Sort.Direction dir = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
		Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sortBy));
		return ResponseEntity.ok(service.getAllOrders(pageable));
	}


	@GetMapping("/{id}")
	public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long id) throws OrderServiceException {
		return ResponseEntity.ok(service.getOrderById(id));
	}

	@PatchMapping("/{id}/status")
	public ResponseEntity<OrderResponseDTO> updateStatus(@PathVariable Long id,
			@Valid @RequestBody OrderStatusUpdateDTO dto) throws OrderServiceException {
		return ResponseEntity.ok(service.updateOrderStatus(id, dto));
	}
}
