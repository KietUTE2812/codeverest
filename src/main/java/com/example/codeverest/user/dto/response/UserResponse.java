package com.example.codeverest.user.dto.response;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

import com.example.codeverest.user.entity.Role;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Builder
public class UserResponse {
    String id;
    String username;
    String fullName;
    String email;
    String address;
    String phoneNumber;
    String avatarUrl;
    String bio;
    LocalDate dateOfBirth;
    List<Role> roles;
    boolean isVerified;
}
