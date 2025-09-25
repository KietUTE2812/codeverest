package com.example.codeverest.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.codeverest.user.dto.request.RoleRequest;
import com.example.codeverest.user.dto.response.RoleResponse;
import com.example.codeverest.user.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {   
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest roleRequest);

    RoleResponse toRoleResponse(Role role);

}
