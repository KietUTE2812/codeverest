package com.example.codeverest.repository;
import com.example.codeverest.entity.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.example.codeverest.entity.User;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, String> {
    Optional<VerificationToken> findByToken(String token);
    void deleteByUser(User user);
}
