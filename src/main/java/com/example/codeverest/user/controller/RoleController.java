package com.example.codeverest.user.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.codeverest.user.dto.request.RoleRequest;
import com.example.codeverest.user.dto.response.RoleResponse;
import com.example.codeverest.user.service.RoleService;
import com.example.codeverest.shared.dto.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/roles")
@PreAuthorize("hasRole('ADMIN')") // trả về exception nếu dạng AccessDeniedException
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class RoleController {

    RoleService roleService;

    @PostMapping("")
    public ApiResponse<RoleResponse> createRole(@RequestBody @Valid RoleRequest request) {
        var role = roleService.create(request);
        return ApiResponse.<RoleResponse>builder()
                .success(true)
                .data(role)
                .build();
    }
    @GetMapping("")
    public ApiResponse<List<RoleResponse>> getAllRoles() {
        var roles = roleService.getAll();
        return ApiResponse.<List<RoleResponse>>builder()
                .success(true)
                .data(roles)
                .build();
    }

    @DeleteMapping("/{roleName}")
    public ApiResponse<Void> deleteRole(@PathVariable String roleName) {
        roleService.delete(roleName);
        return ApiResponse.<Void>builder()
                .success(true)
                .build();
    }
    @PutMapping("/{id}")
    public ApiResponse<RoleResponse> updateRole(@PathVariable String id, @RequestBody @Valid RoleRequest request) {
        var role = roleService.update(id, request);
        return ApiResponse.<RoleResponse>builder()
                .success(true)
                .data(role)
                .build();
    }

}
