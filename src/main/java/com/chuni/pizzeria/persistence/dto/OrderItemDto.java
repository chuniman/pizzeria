package com.chuni.pizzeria.persistence.dto;

public record OrderItemDto(Long idOrder,
                           Long idPizza,
                           Integer quantity,
                           Double price) {
}
