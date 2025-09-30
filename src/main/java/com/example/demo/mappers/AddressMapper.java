package com.example.demo.mappers;

import com.example.demo.dto.AddressDto;
import com.example.demo.model.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface AddressMapper{

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "productId", source = "product.id")
    AddressDto toDto(Address address);

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "productId", ignore = true)
    Address toEntity(AddressDto addressDto);

    List<AddressDto> toDtoList(List<Address> addresses);

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "productId", ignore = true)
    void updateEntityFromDto(AddressDto addressDto, @MappingTarget Address address);
}
