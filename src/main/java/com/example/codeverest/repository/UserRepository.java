package com.example.codeverest.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<List<User>> findByUsernameContainingIgnoreCaseOrEmailContainingIgnoreCase(String username, String email);
}
