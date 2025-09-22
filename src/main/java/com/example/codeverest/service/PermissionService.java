package com.example.codeverest.service;

import org.springframework.stereotype.Service;

import com.example.codeverest.dto.request.PermissionRequest;
import com.example.codeverest.dto.response.PermissionResponse;
import com.example.codeverest.entity.Permission;
import com.example.codeverest.enums.ErrorCode;
import com.example.codeverest.exception.AppException;
import com.example.codeverest.mapper.PermissionMapper;
import com.example.codeverest.repository.PermissionRepository;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)

public class PermissionService {

    PermissionRepository permissionRepository;
    PermissionMapper permissionMapper;

    public PermissionResponse create(PermissionRequest request) {
        Permission permission = permissionMapper.toPermission(request);
        var exist = permissionRepository.existsByName(request.getName());
        if (exist) {
            throw new AppException(ErrorCode.PERMISSION_EXISTED);
        }
        permissionRepository.save(permission);
        return permissionMapper.toPermissionResponse(permission);
    }

    public List<PermissionResponse> getAll(String filter) {
        var permissions = permissionRepository.findByNameContaining(filter);
        return permissions.stream()
                .map(permissionMapper::toPermissionResponse)
                .toList();
    }

    public void delete(String permissionName) {
        permissionRepository.deleteById(permissionName);
    }

    public PermissionResponse update(String id, PermissionRequest request) {
        var permission = permissionRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PERMISSION_NOT_FOUND));
        permission.setDescription(request.getDescription());
        permissionRepository.save(permission);
        return permissionMapper.toPermissionResponse(permission);
    }
}
