package com.example.demo.mappers;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.WishlistDto;
import com.example.demo.model.Order;
import com.example.demo.model.Wishlist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;
@Mapper(config = ConfigMapper.class)
public interface WishlistMapper{

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "userId", source = "user.id")
    WishlistDto toDto(Wishlist wishlist);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    Wishlist toEntity(WishlistDto wishlistDto);

    List<WishlistDto> toDtoList(List<Wishlist> wishlists);

    List<Wishlist> toEntityList(List<WishlistDto> wishlistDtos);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDto(WishlistDto wishlistDto, @MappingTarget Wishlist wishlist);
}
