package com.example.demo.mappers;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.RecentlyViewedProductsDto;
import com.example.demo.model.Order;
import com.example.demo.model.RecentlyViewedProducts;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface RecentlyViewedProductsMapper{

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "userId", source = "user.id")
    RecentlyViewedProductsDto toDto(RecentlyViewedProducts recentlyViewedProducts);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    RecentlyViewedProducts toEntity(RecentlyViewedProductsDto recentlyViewedProductsDto);

    List<RecentlyViewedProductsDto> toDtoList(List<RecentlyViewedProducts> recentlyViewedProducts);

    List<RecentlyViewedProducts> toEntityList(List<RecentlyViewedProductsDto> recentlyViewedProductsDtos);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDto(RecentlyViewedProductsDto recentlyViewedProductsDto, @MappingTarget RecentlyViewedProducts recentlyViewedProducts);
}
