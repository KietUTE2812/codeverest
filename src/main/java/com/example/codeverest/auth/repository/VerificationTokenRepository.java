package com.example.codeverest.auth.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.example.codeverest.auth.entity.VerificationToken;
import com.example.codeverest.user.entity.User;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, String> {
    Optional<VerificationToken> findByToken(String token);
    void deleteByUser(User user);
}
