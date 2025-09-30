package com.example.demo.mappers;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.RatingDto;
import com.example.demo.model.Order;
import com.example.demo.model.Rating;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface RatingMapper {
    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "userId", source = "user.id")
    RatingDto toDto(Rating rating);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    Rating toEntity(RatingDto ratingDto);

    List<RatingDto> toDtoList(List<Rating> ratings);

    List<Rating> toEntityList(List<RatingDto> ratingDtos);

    @Mapping(target = "product", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDto(RatingDto ratingDto, @MappingTarget Rating rating);
}
