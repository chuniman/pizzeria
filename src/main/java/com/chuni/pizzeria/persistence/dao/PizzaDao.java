package com.chuni.pizzeria.persistence.dao;

import com.chuni.pizzeria.persistence.entity.PizzaEntity;
import org.springframework.data.domain.Limit;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PizzaDao extends CrudRepository<PizzaEntity,Integer> {

    PizzaEntity findByName(String name);

    List<PizzaEntity> findAllByDescriptionContainingIgnoreCase(String description);

    int countByVegetarianTrue();
}
