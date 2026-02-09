package org.president.ecommerce.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.president.ecommerce.DTO.Response.UserDto;
import org.president.ecommerce.Entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(User user);

    @Mapping(target = "password", ignore = true)
    User toEntity(UserDto userDto);
}
