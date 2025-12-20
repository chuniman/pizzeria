package com.chuni.pizzeria.web.controller;

import com.chuni.pizzeria.persistence.dto.OrderDto;
import com.chuni.pizzeria.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PostMapping
    public ResponseEntity<?> addOrder(@RequestBody OrderDto order) {
        return ResponseEntity.ok(orderService.addOrder(order));
    }

    @GetMapping("/before/{date}")
    public ResponseEntity<List<?>> getOrdersBefore(@PathVariable LocalDateTime date) {
        return ResponseEntity.ok(orderService.getOrdersBefore(date));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.deleteOrder(id)+", se borro la order con id: "+ id);

    }

}
