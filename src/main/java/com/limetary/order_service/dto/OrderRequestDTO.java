package com.limetary.order_service.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;

public class OrderRequestDTO {

	@NotBlank
	private String customerName;

	@NotNull
	@Size(min = 1)
	private List<@NotBlank String> items;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = false)
	private BigDecimal totalAmount;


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

}