package com.example.codeverest.profile;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.codeverest.profile.entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, String> {

}
