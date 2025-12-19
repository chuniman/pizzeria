package com.chuni.pizzeria.persistence.dto;

import java.math.BigDecimal;

public record PizzaFavoritaCustomerDto(Long idCustomer, Long idPizza, BigDecimal total) {
}
