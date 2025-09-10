package com.limetary.order_service.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import com.limetary.order_service.entity.OrderStatus;

public class OrderResponseDTO {

	private Long id;
	private String customerName;
	private List<String> items;
	private BigDecimal totalAmount;
	private OffsetDateTime orderTime;
	private OrderStatus status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public List<String> getItems() {
		return items;
	}

	public void setItems(List<String> items) {
		this.items = items;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public OffsetDateTime getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(OffsetDateTime orderTime) {
		this.orderTime = orderTime;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}
}