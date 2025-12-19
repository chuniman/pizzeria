package com.chuni.pizzeria.persistence.dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDto(Long idCustomer,
                       LocalDateTime orderDate,
                       Double totalPrice,
                       String method,
                       String additionalInfo,
                       List<OrderItemDto> items) {
}
