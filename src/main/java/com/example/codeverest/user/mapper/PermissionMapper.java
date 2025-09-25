package com.example.codeverest.user.mapper;
import org.mapstruct.Mapper;

import com.example.codeverest.user.dto.request.PermissionRequest;
import com.example.codeverest.user.dto.response.PermissionResponse;
import com.example.codeverest.user.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    Permission toPermission(PermissionRequest request);
    PermissionResponse toPermissionResponse(Permission permission);
}
