package com.example.demo.mappers;

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.model.Address;
import com.example.demo.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface ProductMapper {

    ProductDto toDto(Product product);

    Product toEntity(ProductDto productDto);

    List<ProductDto> toDtoList(List<Product> products);

    List<Product> toEntityList(List<ProductDto> productDtos);

    void updateEntityFromDto(ProductDto productDto, @MappingTarget Product product);
}
