package com.example.codeverest.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.entity.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
    boolean existsByName(String name);
}
