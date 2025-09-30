package com.example.demo.mappers;

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.RatingDto;
import com.example.demo.model.Address;
import com.example.demo.model.Category;
import com.example.demo.model.Rating;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface CategoryMapper {

    @Mapping(target = "productId", source = "product.id")
    CategoryDto toDto(Category category);

    @Mapping(target = "product", ignore = true)
    Category toEntity(CategoryDto categoryDto);

    List<CategoryDto> toDtoList(List<Category> categories);

    List<Category> toEntityList(List<CategoryDto> categoryDtos);

    @Mapping(target = "product", ignore = true)
    void updateEntityFromDto(CategoryDto categoryDto, @MappingTarget Category category);
}
