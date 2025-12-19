package com.chuni.pizzeria.service;

import com.chuni.pizzeria.persistence.entity.PizzaEntity;
import com.chuni.pizzeria.persistence.repository.PizzaRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PizzaService {
    private PizzaRepository pizzaRepository;

    public PizzaService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    public Page<PizzaEntity> getAll(Integer page, Integer elements, String sort) {
        return pizzaRepository.getAll(page, elements, sort);
    }

    public PizzaEntity getPizzaById(Integer id) {
        return pizzaRepository.getPizzaById(id);
    }

    public PizzaEntity insertPizza (PizzaEntity pizza) {
        return pizzaRepository.insertPizza(pizza);
    }

    public PizzaEntity updatePizza (PizzaEntity pizza) {
        return pizzaRepository.updatePizza(pizza);
    }

    public boolean deletePizza (Integer id) {
        return pizzaRepository.deletePizza(id);
    }

    public PizzaEntity getPizzaByName(String name) {
        return pizzaRepository.getPizzaByName(name);
    }

    public List<PizzaEntity> getPizzaContainingDescription(String description) {
        return pizzaRepository.getPizzaContainingDescription(description);
    }

    public int pizzaCountByVegetarianTrue() {
       return pizzaRepository.pizzaCountByVegetarianTrue();
    }


    }
