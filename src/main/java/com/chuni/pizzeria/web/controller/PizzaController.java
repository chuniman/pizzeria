package com.chuni.pizzeria.web.controller;

import com.chuni.pizzeria.persistence.entity.PizzaEntity;
import com.chuni.pizzeria.service.PizzaService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pizza")
public class PizzaController {
    private PizzaService pizzaService;

    public PizzaController(PizzaService pizzaService) {
        this.pizzaService = pizzaService;
    }


    @GetMapping
    public ResponseEntity<Page<PizzaEntity>> getPizzas(@RequestParam(defaultValue = "0") Integer page,
                                                       @RequestParam(defaultValue = "10") Integer elements,
                                                       @RequestParam(defaultValue = "price") String sort) {
        return ResponseEntity.ok(pizzaService.getAll(page, elements, sort));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PizzaEntity> getPizzaById(@PathVariable Integer id) {
        return ResponseEntity.ok(pizzaService.getPizzaById(id));
    }

    @PostMapping
    public ResponseEntity<PizzaEntity> insertPizza(@RequestBody PizzaEntity pizza) {
        return ResponseEntity.ok(pizzaService.insertPizza(pizza));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PizzaEntity> updatePizza(@PathVariable Integer id, @RequestBody PizzaEntity pizza) {
        pizza.setIdPizza(id.longValue());
        return ResponseEntity.ok(pizzaService.updatePizza(pizza));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePizza(@PathVariable Integer id) {
        pizzaService.deletePizza(id);
        return ResponseEntity.ok("Borrado");
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<PizzaEntity> getPizzaByName(@PathVariable String name) {
        return ResponseEntity.ok(pizzaService.getPizzaByName(name));
    }

    @GetMapping("/description/{description}")
    public ResponseEntity<List<PizzaEntity>> getPizzaContainingDescription(@PathVariable String description) {
        return ResponseEntity.ok(pizzaService.getPizzaContainingDescription(description));
    }

    @GetMapping("/vegetarian/count")
    public ResponseEntity<?> getPizzaVegetarianCount() {
        return ResponseEntity.ok(pizzaService.pizzaCountByVegetarianTrue());
    }

}
