package com.example.codeverest.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.user.entity.Permission;

import java.util.List;

public interface PermissionRepository extends JpaRepository<Permission, String> {
    Optional<Permission> findByName(String name);
    List<Permission> findByNameContaining(String filter);
    boolean existsByName(String name);
}
