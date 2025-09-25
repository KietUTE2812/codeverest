package com.example.codeverest.auth.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.auth.entity.InvalidatedToken;

public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken, String> {
} 
