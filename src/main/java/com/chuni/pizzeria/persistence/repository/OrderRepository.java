package com.chuni.pizzeria.persistence.repository;

import com.chuni.pizzeria.persistence.dao.CustomerDao;
import com.chuni.pizzeria.persistence.dao.OrderDao;
import com.chuni.pizzeria.persistence.dto.OrderDto;
import com.chuni.pizzeria.persistence.dto.OrderItemDto;
import com.chuni.pizzeria.persistence.entity.CustomerEntity;
import com.chuni.pizzeria.persistence.entity.OrderEntity;
import com.chuni.pizzeria.persistence.entity.OrderItemEntity;
import com.chuni.pizzeria.persistence.entity.PizzaEntity;
import com.chuni.pizzeria.persistence.mapper.OrderItemMapper;
import com.chuni.pizzeria.persistence.mapper.OrderMapper;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class OrderRepository {
    private OrderDao orderDao;
    private OrderMapper orderMapper;
    private CustomerDao customerDao;
    private OrderItemMapper orderItemMapper;
    @PersistenceContext
    private EntityManager em;

    public OrderRepository(OrderDao orderDao, OrderMapper orderMapper,
                           CustomerDao customerDao, OrderItemMapper orderItemMapper,
                           EntityManager em) {
        this.orderDao = orderDao;
        this.orderMapper = orderMapper;
        this.customerDao = customerDao;
        this.orderItemMapper = orderItemMapper;
        this.em = em;
    }

    public OrderDto addOrder(OrderDto order) {

        // buscar Customer
        CustomerEntity customerEntity = customerDao.findById(order.idCustomer()).get();

        // crear Order base
        OrderEntity orderEntity = orderMapper.toEntity(order);
        orderEntity.setCustomer(customerEntity);

        for (OrderItemDto orderItemDto : order.items()) {
            OrderItemEntity orderItemEntity = orderItemMapper.toEntity(orderItemDto);

            PizzaEntity pizza =
                    em.getReference(PizzaEntity.class, orderItemDto.idPizza());
            orderItemEntity.setPizza(pizza);
            orderEntity.addItem(orderItemEntity);
        }

        orderDao.save(orderEntity);

        return orderMapper.toDto(orderEntity);
    }

    public OrderEntity getOrderById(Long id) {
        return orderDao.findById(id).orElseThrow();
    }

    public List<OrderEntity> getOrdersBefore(LocalDateTime date) {
        return orderDao.findAllByOrderDateBefore(date);
    }

    public boolean deleteOrder(Long id){
        orderDao.deleteById(id);
        return true;
        //Podria poner algo como false si hay errores o un try an catch pero es una prueba esto
    }

}