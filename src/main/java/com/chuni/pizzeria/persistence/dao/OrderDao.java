package com.chuni.pizzeria.persistence.dao;

import com.chuni.pizzeria.persistence.entity.OrderEntity;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderDao extends CrudRepository<OrderEntity,Long> {

    List<OrderEntity> findAllByOrderDateBefore(LocalDateTime date);



}
