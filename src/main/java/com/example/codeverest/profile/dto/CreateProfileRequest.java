package com.example.codeverest.profile.dto;

import com.example.codeverest.shared.validator.DobConstraint;
import java.time.LocalDate;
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
public class CreateProfileRequest {
    String userId;
    String avatarUrl;

    @DobConstraint(minAge = 18)
    LocalDate dateOfBirth;
    
    String address;
    String phoneNumber;
    String bio;
}
