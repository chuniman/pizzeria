package com.chuni.pizzeria.persistence.repository;

import com.chuni.pizzeria.persistence.dao.PizzaDao;
import com.chuni.pizzeria.persistence.dao.PizzaPagSortRepository;
import com.chuni.pizzeria.persistence.entity.PizzaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PizzaRepository {
    private PizzaDao pizzaDao;
    private PizzaPagSortRepository pizzaPagSortRepository;

    public PizzaRepository(PizzaDao pizzaDao, PizzaPagSortRepository pizzaPagSortRepository) {
        this.pizzaDao = pizzaDao;
        this.pizzaPagSortRepository = pizzaPagSortRepository;
    }

    //Con el paging entrega elements cantidad de elementos y comienza en el id (page * elements) + 1
    //el tercero es el Sort, indico por que parametro quiero ordenar
    public Page<PizzaEntity> getAll(Integer page, Integer elements, String sort) {
        Pageable pageable = PageRequest.of(page, elements, Sort.by(Sort.Direction.DESC,sort));
        return pizzaPagSortRepository.findAll(pageable);
    }

    public PizzaEntity getPizzaById(Integer id) {
        return pizzaDao.findById(id).get();
    }

    public PizzaEntity insertPizza (PizzaEntity pizza) {
        return pizzaDao.save(pizza);
    }

    public PizzaEntity updatePizza (PizzaEntity pizza) {
        return pizzaDao.save(pizza);
    }

    public boolean deletePizza (Integer id) {
         pizzaDao.deleteById(id);
         return true;
    }

    public PizzaEntity getPizzaByName(String name) {
        return pizzaDao.findByName(name);
    }

    public List<PizzaEntity> getPizzaContainingDescription(String description) {
        return pizzaDao.findAllByDescriptionContainingIgnoreCase(description);
    }

    public int pizzaCountByVegetarianTrue() {
        return pizzaDao.countByVegetarianTrue();
    }


}
