package com.chuni.pizzeria.persistence.dao;

import com.chuni.pizzeria.persistence.entity.PizzaEntity;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PizzaPagSortRepository extends PagingAndSortingRepository<PizzaEntity,Long> {

}
