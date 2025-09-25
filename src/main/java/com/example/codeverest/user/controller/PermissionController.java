package com.example.codeverest.user.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.codeverest.user.dto.request.PermissionRequest;
import com.example.codeverest.user.dto.response.PermissionResponse;
import com.example.codeverest.user.service.PermissionService;
import com.example.codeverest.shared.dto.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/permissions")
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class PermissionController {
    PermissionService permissionService;

    @PostMapping("")
    public ApiResponse<PermissionResponse> createPermission(@RequestBody @Valid PermissionRequest request) {
        var permission = permissionService.create(request);
        return ApiResponse.<PermissionResponse>builder()
                .success(true)
                .data(permission)
                .build();
    }
    @GetMapping("")
    public ApiResponse<List<PermissionResponse>> getAllPermissions(@RequestParam(required = false) String filter) {
        var permissions = permissionService.getAll(filter);
        return ApiResponse.<List<PermissionResponse>>builder()
                .success(true)
                .data(permissions)
                .build();
    }
    @DeleteMapping("/{permissionName}")
    public ApiResponse<Void> deletePermission(@PathVariable String permissionName) {
        permissionService.delete(permissionName);
        return ApiResponse.<Void>builder()
                .success(true)
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<PermissionResponse> updatePermission(@PathVariable String id, @RequestBody @Valid PermissionRequest request) {
        var permission = permissionService.update(id, request);
        return ApiResponse.<PermissionResponse>builder()
                .success(true)
                .data(permission)
                .build();
    }

}
