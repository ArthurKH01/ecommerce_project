package com.example.demo.mappers;

import com.example.demo.dto.AddressDto;
import com.example.demo.dto.ResetPasswordDto;
import com.example.demo.model.Address;
import com.example.demo.model.ResetPassword;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(config = ConfigMapper.class)
public interface ResetPasswordMapper {

    @Mapping(target = "userId", source = "user.id")
    ResetPasswordDto toDto(ResetPassword resetPassword);

    @Mapping(target = "user", ignore = true)
    ResetPassword toEntity(ResetPasswordDto resetPasswordDto);

    List<ResetPasswordDto> toDtoList(List<ResetPassword> resetPasswords);

    List<ResetPassword> toEntityList(List<ResetPasswordDto> resetPasswordDtos);

    @Mapping(target = "user", ignore = true)
    void updateEntityFromDto(ResetPasswordDto resetPasswordDto, @MappingTarget ResetPassword resetPassword);
}
