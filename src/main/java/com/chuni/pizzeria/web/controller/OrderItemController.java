package com.chuni.pizzeria.web.controller;

import com.chuni.pizzeria.persistence.dto.PizzaFavoritaCustomerDto;
import com.chuni.pizzeria.persistence.dto.PizzasMasVendidasDto;
import com.chuni.pizzeria.service.OrderItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orderitem")
public class OrderItemController {
    private OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping("/pizza/mas-vendida")
    public ResponseEntity<List<PizzasMasVendidasDto>> getPizzasMasVendidas() {
        return ResponseEntity.ok(orderItemService.getPizzasMasVendidas());
    }

    @GetMapping("/customer/pizza-favorita")
    public ResponseEntity<List<PizzaFavoritaCustomerDto>> getPizzasFavoritasDeCustomers() {
        return  ResponseEntity.ok(orderItemService.getPizzasFavoritasDeCustomers());
    }

}
