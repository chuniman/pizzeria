package com.chuni.pizzeria.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pizza")
@Getter
@Setter
@NoArgsConstructor
public class PizzaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pizza")
    private Long idPizza;

    @Column(nullable = false,length = 30,unique = true)
    private String name;

    @Column(length = 150)
    private String description;

    @Column(columnDefinition = "Decimal(5,2)")
    private Double price;
    private boolean vegetarian;
    private boolean available;

}
