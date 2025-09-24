package com.example.codeverest.entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import jakarta.validation.constraints.Email;
import java.util.List;
import jakarta.persistence.ManyToMany;
import com.example.codeverest.enums.AuthProvider;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
@Table(name = "users")
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;    

    @Column(unique = true, nullable = false)
    String username;

    String fullName;

    @Email
    @Column(unique = true, nullable = false)
    String email;

    @Column(nullable = false)
    String password;

    @ManyToMany
    List<Role> roles;

    @Column(nullable = false, columnDefinition = "boolean default false", name = "is_verified")
    boolean isVerified;

    @Enumerated(EnumType.STRING)
    AuthProvider authProvider;
}
