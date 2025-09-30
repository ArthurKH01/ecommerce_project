package com.example.demo.mappers;

import com.example.demo.dto.CartDto;
import com.example.demo.model.Cart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface CartMapper{

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "productId", source = "product.id")
    CartDto toDto(Cart cart);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "product", ignore = true)
    Cart toEntity(CartDto cartDto);

    List<CartDto> toDtoList(List<Cart> carts);

    List<Cart> toEntityList(List<CartDto> cartDtos);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "product", ignore = true)
    void updateEntityFromDto(CartDto cartDto, @MappingTarget Cart cart);
}
