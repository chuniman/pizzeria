package com.chuni.pizzeria.persistence.mapper;

import com.chuni.pizzeria.persistence.dto.OrderDto;
import com.chuni.pizzeria.persistence.entity.OrderEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = OrderItemMapper.class )
public interface OrderMapper {

    @Mapping(target = "idCustomer", source = "customer.idCustomer")
    OrderDto toDto(OrderEntity orderEntity);

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "items", ignore = true)
    OrderEntity toEntity(OrderDto orderDto);
}
