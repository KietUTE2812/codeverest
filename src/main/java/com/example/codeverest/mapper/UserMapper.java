package com.example.codeverest.mapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.codeverest.dto.request.CreateUserRequest;
import com.example.codeverest.dto.request.UpdateUserRequest;
import com.example.codeverest.dto.response.UserResponse;
import com.example.codeverest.entity.User;

import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    User toUser(CreateUserRequest request);
    UserResponse toUserResponse(User user);

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE) // Null thì không map vào giá trị có sẵn
    void updateUser(UpdateUserRequest request, @MappingTarget User user);
}
