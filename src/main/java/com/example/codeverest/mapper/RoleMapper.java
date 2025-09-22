package com.example.codeverest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.codeverest.dto.request.RoleRequest;
import com.example.codeverest.dto.response.RoleResponse;
import com.example.codeverest.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {   
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest roleRequest);

    RoleResponse toRoleResponse(Role role);

}
