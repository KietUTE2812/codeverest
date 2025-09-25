package com.example.codeverest.user.service;

import org.springframework.stereotype.Service;

import com.example.codeverest.user.dto.request.RoleRequest;
import com.example.codeverest.user.dto.response.RoleResponse;
import com.example.codeverest.user.entity.Role;
import com.example.codeverest.user.mapper.RoleMapper;
import com.example.codeverest.user.repository.PermissionRepository;
import com.example.codeverest.user.repository.RoleRepository;
import com.example.codeverest.shared.enums.ErrorCode;
import com.example.codeverest.shared.exception.AppException;

import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class RoleService {

    RoleRepository roleRepository;
    PermissionRepository permissionRepository;
    RoleMapper roleMapper;
    
    public RoleResponse create(RoleRequest request) {
        Role role = roleMapper.toRole(request);
        var exist = roleRepository.existsByName(request.getName());
        if (exist) {
            throw new AppException(ErrorCode.ROLE_EXISTED);
        }
        var permissions = permissionRepository.findAllById(request.getPermissions());
        if (permissions.isEmpty()) {
            throw new AppException(ErrorCode.UNCATEGORIZED_EXCEPTION);
        }
        role.setPermissions(new HashSet<>(permissions));
        roleRepository.save(role);
        return roleMapper.toRoleResponse(role);
    }
    
    public List<RoleResponse> getAll() {
        var roles = roleRepository.findAll();
        return roles.stream().map(roleMapper::toRoleResponse).toList();
    }

    public void delete(String roleName) {
        roleRepository.deleteById(roleName);
    }

    public RoleResponse update(String id, RoleRequest request) {
        var role = roleRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
        role.setName(request.getName());
        role.setDescription(request.getDescription());
        var permissions = permissionRepository.findAllById(request.getPermissions());
        if (permissions.isEmpty()) {
            throw new AppException(ErrorCode.UNCATEGORIZED_EXCEPTION);
        }
        role.setPermissions(new HashSet<>(permissions));
        roleRepository.save(role);
        return roleMapper.toRoleResponse(role);
    }

}
