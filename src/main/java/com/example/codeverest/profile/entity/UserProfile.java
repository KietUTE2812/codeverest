package com.example.codeverest.profile.entity;

import java.time.LocalDate;

import com.example.codeverest.shared.validator.DobConstraint;
import com.example.codeverest.user.entity.User;
import lombok.Builder;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.GenerationType;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @OneToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @MapsId // Đảm bảo rằng UserProfile và User chia sẻ cùng một ID
    @JoinColumn(name = "user_id")
    User user;

    String phoneNumber;
    String address;
    String avatarUrl;

    @Column(columnDefinition = "DATE")
    @DobConstraint(minAge = 18)
    LocalDate dateOfBirth;

    @Column(columnDefinition = "TEXT")
    String bio;
}
