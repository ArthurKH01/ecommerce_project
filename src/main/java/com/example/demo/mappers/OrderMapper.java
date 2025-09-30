package com.example.demo.mappers;

import com.example.demo.dto.OrderDto;
import com.example.demo.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
@Mapper(config = ConfigMapper.class)
public interface OrderMapper{

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "userId", source = "user.id")
    OrderDto toDto(Order order);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    Order toEntity(OrderDto orderDto);

    List<OrderDto> toDtoList(List<Order> orders);

    List<Order> toEntityList(List<OrderDto> orderDtos);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDto(OrderDto orderDto, @MappingTarget Order order);
}
