package com.chuni.pizzeria.service;

import com.chuni.pizzeria.persistence.dto.OrderDto;
import com.chuni.pizzeria.persistence.entity.OrderEntity;
import com.chuni.pizzeria.persistence.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderDto addOrder(OrderDto order) {
        return orderRepository.addOrder(order);
    }

    public OrderEntity getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }

    public List<OrderEntity> getOrdersBefore(LocalDateTime date) {
        return orderRepository.getOrdersBefore(date);
    }

    public boolean deleteOrder(Long id){
        return orderRepository.deleteOrder(id);
    }


    }
