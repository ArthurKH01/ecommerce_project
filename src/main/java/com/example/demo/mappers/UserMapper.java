package com.example.demo.mappers;

import com.example.demo.dto.UserCreateDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.dto.UserUpdateDto;
import com.example.demo.model.Address;
import com.example.demo.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;


@Mapper(config = ConfigMapper.class,
        uses = {
                AddressMapper.class
        })
public interface UserMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "fullName", source = "fullName")
    @Mapping(target = "phone", source = "phone")
    @Mapping(target = "addressDto", source = "address")
    UserResponseDto toDto(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "updateDate", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "resetPassword", ignore = true)
    @Mapping(target = "carts", ignore = true)
    @Mapping(target = "orders", ignore = true)
    @Mapping(target = "ratings", ignore = true)
    @Mapping(target = "recentlyViewedProducts", ignore = true)
    @Mapping(target = "tokens", ignore = true)
    @Mapping(target = "wishlists", ignore = true)
    User toEntity(UserCreateDto userCreateDto);

    List<UserResponseDto> toDtoList(List<User> users);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "updateDate", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "resetPassword", ignore = true)
    @Mapping(target = "carts", ignore = true)
    @Mapping(target = "orders", ignore = true)
    @Mapping(target = "ratings", ignore = true)
    @Mapping(target = "recentlyViewedProducts", ignore = true)
    @Mapping(target = "tokens", ignore = true)
    @Mapping(target = "wishlists", ignore = true)
    void updateEntityFromDto(UserUpdateDto userUpdateDto, @MappingTarget User user);
}
