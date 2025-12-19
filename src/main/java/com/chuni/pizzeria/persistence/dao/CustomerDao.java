package com.chuni.pizzeria.persistence.dao;

import com.chuni.pizzeria.persistence.entity.CustomerEntity;
import org.springframework.data.repository.CrudRepository;

public interface CustomerDao  extends CrudRepository<CustomerEntity,Long> {
}
