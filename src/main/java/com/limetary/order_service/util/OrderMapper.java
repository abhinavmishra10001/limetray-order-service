package com.limetary.order_service.util;





import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;


import com.limetary.order_service.dto.OrderRequestDTO;
import com.limetary.order_service.dto.OrderResponseDTO;
import com.limetary.order_service.entity.OrderEntity;
import com.limetary.order_service.entity.OrderStatus;

public final class OrderMapper {

    private OrderMapper() {}

    public static OrderEntity toEntity(OrderRequestDTO dto) {
        OrderEntity entity = new OrderEntity();
        entity.setCustomerName(dto.getCustomerName());
        entity.setItems(String.join(",", dto.getItems())); // store as "item1,item2"
        entity.setTotalAmount(dto.getTotalAmount());
        entity.setOrderTime(OffsetDateTime.now(ZoneOffset.systemDefault()));
        entity.setStatus(OrderStatus.CREATED);
        return entity;
    }

    public static OrderResponseDTO toDto(OrderEntity entity) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(entity.getId());
        dto.setCustomerName(entity.getCustomerName());
        dto.setItems(Arrays.asList(entity.getItems().split(","))); // simple split
        dto.setTotalAmount(entity.getTotalAmount());
        dto.setOrderTime(entity.getOrderTime());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}
