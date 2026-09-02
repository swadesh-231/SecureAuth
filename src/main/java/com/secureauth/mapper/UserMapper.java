package com.secureauth.mapper;

import com.secureauth.dto.RegisterRequest;
import com.secureauth.dto.RegisterResponse;
import com.secureauth.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", source = "encodedPassword")
    User toEntity(RegisterRequest request, String encodedPassword);

    RegisterResponse toRegisterResponse(User user);
}