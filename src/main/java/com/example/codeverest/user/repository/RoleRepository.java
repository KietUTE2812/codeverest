package com.example.codeverest.user.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.user.entity.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
    boolean existsByName(String name);
    java.util.Optional<Role> findByName(String name);
}
