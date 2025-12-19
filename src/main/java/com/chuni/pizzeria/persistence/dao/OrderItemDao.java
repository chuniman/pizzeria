package com.chuni.pizzeria.persistence.dao;

import com.chuni.pizzeria.persistence.dto.PizzaFavoritaCustomerDto;
import com.chuni.pizzeria.persistence.dto.PizzasMasVendidasDto;
import com.chuni.pizzeria.persistence.entity.OrderItemEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface OrderItemDao extends CrudRepository<OrderItemEntity, Long> {

    @Query(value = """
        select new com.chuni.pizzeria.persistence.dto.PizzasMasVendidasDto(
                oi.pizza.idPizza, sum(oi.quantity))
        from OrderItemEntity oi
        group by oi.pizza.idPizza
        order by sum(oi.quantity) desc
        """)
    List<PizzasMasVendidasDto> findMasVendidas();

    @Query(value = """
            SELECT
                o.id_customer,
                oi.id_pizza,
                SUM(oi.quantity) AS total_quantity
            FROM order_items oi
            JOIN orders o ON o.id_order= oi.id_order
            GROUP BY o.id_customer, oi.id_pizza
            HAVING SUM(oi.quantity) = (
                SELECT MAX(total_per_pizza)
                FROM (
                    SELECT SUM(oi2.quantity) AS total_per_pizza
                    FROM order_items oi2
                    JOIN orders o2 ON o2.id_order = oi2.id_order
                    WHERE o2.id_customer = o.id_customer
                    GROUP BY oi2.id_pizza
                ) t
            )
            """,nativeQuery = true)
List<PizzaFavoritaCustomerDto> pizzaFavoritasDeCustomers();


}
