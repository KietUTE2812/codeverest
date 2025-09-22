package com.example.codeverest.mapper;
import org.mapstruct.Mapper;

import com.example.codeverest.dto.request.PermissionRequest;
import com.example.codeverest.dto.response.PermissionResponse;
import com.example.codeverest.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {

    Permission toPermission(PermissionRequest request);
    PermissionResponse toPermissionResponse(Permission permission);
}
