package com.example.codeverest.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.entity.InvalidatedToken;

public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken, String> {
} 
