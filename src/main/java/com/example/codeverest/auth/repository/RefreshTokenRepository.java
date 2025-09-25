package com.example.codeverest.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RefreshTokenRepository extends JpaRepository<com.example.codeverest.auth.entity.RefreshToken, String> {
    java.util.Optional<com.example.codeverest.auth.entity.RefreshToken> findByToken(String token);
}
