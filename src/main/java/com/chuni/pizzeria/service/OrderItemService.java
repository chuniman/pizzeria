package com.chuni.pizzeria.service;

import com.chuni.pizzeria.persistence.dto.PizzaFavoritaCustomerDto;
import com.chuni.pizzeria.persistence.dto.PizzasMasVendidasDto;
import com.chuni.pizzeria.persistence.repository.OrderItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemService {
    private OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<PizzasMasVendidasDto> getPizzasMasVendidas() {
        return orderItemRepository.getPizzasMasVendidas();
    }

    public List<PizzaFavoritaCustomerDto> getPizzasFavoritasDeCustomers(){
        return  orderItemRepository.getPizzasFavoritasDeCustomers();
    }
}
