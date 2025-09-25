package com.example.codeverest.user.mapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.codeverest.user.dto.request.CreateUserRequest;
import com.example.codeverest.user.dto.request.UpdateUserRequest;
import com.example.codeverest.user.dto.response.UserResponse;
import com.example.codeverest.user.entity.User;
import org.mapstruct.Mapping;

import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "isVerified", ignore = true)
    @Mapping(target = "authProvider", ignore = true)
    @Mapping(target = "userProfile", ignore = true)
    User toUser(CreateUserRequest request);

    @Mapping(target = "address", source = "user.userProfile.address")
    @Mapping(target = "avatarUrl", source = "user.userProfile.avatarUrl")
    @Mapping(target = "bio", source = "user.userProfile.bio")
    @Mapping(target = "dateOfBirth", source = "user.userProfile.dateOfBirth")
    @Mapping(target = "phoneNumber", source = "user.userProfile.phoneNumber")
    @Mapping(target = "isVerified", source = "user.verified")
    UserResponse toUserResponse(User user);

    @BeanMapping(
            nullValuePropertyMappingStrategy =
                    NullValuePropertyMappingStrategy.IGNORE) // Null thì không map vào giá trị có sẵn
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "verified", ignore = true)
    @Mapping(target = "authProvider", ignore = true)
    @Mapping(target = "userProfile", ignore = true)
    @Mapping(target = "username", ignore = true)
    void updateUser(UpdateUserRequest request, @MappingTarget User user);
}
