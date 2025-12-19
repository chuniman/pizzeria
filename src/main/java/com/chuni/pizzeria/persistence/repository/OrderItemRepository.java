package com.chuni.pizzeria.persistence.repository;

import com.chuni.pizzeria.persistence.dao.OrderItemDao;
import com.chuni.pizzeria.persistence.dto.PizzaFavoritaCustomerDto;
import com.chuni.pizzeria.persistence.dto.PizzasMasVendidasDto;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderItemRepository {
    private OrderItemDao orderItemDao;

    public OrderItemRepository(OrderItemDao orderItemDao) {
        this.orderItemDao = orderItemDao;
    }

    public List<PizzasMasVendidasDto> getPizzasMasVendidas() {
        return orderItemDao.findMasVendidas();
    }

    public List<PizzaFavoritaCustomerDto> getPizzasFavoritasDeCustomers(){
        return orderItemDao.pizzaFavoritasDeCustomers();
    }

    }
