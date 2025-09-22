package com.example.codeverest.dto.response;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import java.util.List;

import com.example.codeverest.entity.Role;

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
    List<Role> roles;
    boolean isVerified;
}
