package com.example.codeverest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenRepository extends JpaRepository<com.example.codeverest.entity.RefreshToken, String> {
    java.util.Optional<com.example.codeverest.entity.RefreshToken> findByToken(String token);
}
