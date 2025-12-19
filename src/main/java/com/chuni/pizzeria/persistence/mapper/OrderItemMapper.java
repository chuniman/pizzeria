package com.chuni.pizzeria.persistence.mapper;

import com.chuni.pizzeria.persistence.dto.OrderItemDto;
import com.chuni.pizzeria.persistence.entity.OrderItemEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    OrderItemDto toDto(OrderItemEntity orderEntity);

    @Mapping(target = "order", ignore = true)
    @Mapping(target = "pizza", ignore = true)
    OrderItemEntity toEntity(OrderItemDto orderDto);
}
