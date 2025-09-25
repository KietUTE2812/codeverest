package com.example.codeverest.shared.util;

import org.springframework.stereotype.Component;

import com.example.codeverest.auth.repository.VerificationTokenRepository;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Component
@RequiredArgsConstructor(onConstructor = @__(@org.springframework.beans.factory.annotation.Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class EmailUtil {

    VerificationTokenRepository verificationTokenRepository;

    public String generateRandomCode() {
        // Generate a random 6-digit verification code
        int code = (int)(Math.random() * 900000) + 100000;
        if (verificationTokenRepository.findByToken(String.valueOf(code)).isPresent()) {
            return generateRandomCode(); // Regenerate if code already exists
        }
        return String.valueOf(code);
    }

}
