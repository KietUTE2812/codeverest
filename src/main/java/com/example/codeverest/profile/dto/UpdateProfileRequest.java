package com.example.codeverest.profile.dto;

import java.time.LocalDate;

import com.example.codeverest.shared.validator.DobConstraint;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.Builder;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class UpdateProfileRequest {
    String phoneNumber;
    String avatarUrl;

    @DobConstraint(minAge = 18)
    LocalDate dateOfBirth; // YYYY-MM-DD
    
    String address;
    String bio;
}
