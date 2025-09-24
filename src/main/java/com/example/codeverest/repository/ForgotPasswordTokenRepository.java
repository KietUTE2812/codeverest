package com.example.codeverest.repository;
import com.example.codeverest.entity.ForgotPasswordToken;
import com.example.codeverest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ForgotPasswordTokenRepository extends JpaRepository<ForgotPasswordToken, String> {
    Optional<ForgotPasswordToken> findByToken(String token);
    void deleteByUser(User user);
}
