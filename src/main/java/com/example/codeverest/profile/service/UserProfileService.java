package com.example.codeverest.profile.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import com.example.codeverest.profile.UserProfileRepository;
import com.example.codeverest.profile.dto.CreateProfileRequest;
import com.example.codeverest.profile.dto.UpdateProfileRequest;
import com.example.codeverest.profile.entity.UserProfile;
import com.example.codeverest.shared.enums.ErrorCode;
import com.example.codeverest.shared.exception.AppException;
import com.example.codeverest.user.entity.User;
import com.example.codeverest.user.repository.UserRepository;

@Service
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(onConstructor = @__(@org.springframework.beans.factory.annotation.Autowired))
public class UserProfileService {

    UserProfileRepository userProfileRepository;
    UserRepository userRepository;

    public UserProfile getUserProfileById(String userId) {
        return userProfileRepository.findById(userId).orElse(null); // Return null if not found
    }

    // Ensure that only the owner can create their profile
    @PreAuthorize("#request.userId == authentication.principal.id or hasRole('ADMIN')")
    public UserProfile createUserProfile(CreateProfileRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        // Check if profile already exists
        if (userProfileRepository.existsById(user.getId())) {
            throw new AppException(ErrorCode.PROFILE_ALREADY_EXISTS);
        }
        UserProfile userProfile = new UserProfile();
        userProfile.setAddress(request.getAddress());
        userProfile.setAvatarUrl(request.getAvatarUrl());
        userProfile.setDateOfBirth(request.getDateOfBirth());
        userProfile.setPhoneNumber(request.getPhoneNumber());
        userProfile.setBio(request.getBio());
        userProfile.setUser(user);

        return userProfileRepository.save(userProfile);
    }

    // Ensure that only the owner can update their profile
    @PreAuthorize("#userId == authentication.principal.id or hasRole('ADMIN')")
    public UserProfile updateUserProfile(String userId, UpdateProfileRequest request) {
        UserProfile existingProfile = userProfileRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.PROFILE_NOT_FOUND));

        existingProfile.setAddress(request.getAddress());
        existingProfile.setAvatarUrl(request.getAvatarUrl());
        existingProfile.setDateOfBirth(request.getDateOfBirth());
        existingProfile.setPhoneNumber(request.getPhoneNumber());
        existingProfile.setBio(request.getBio());

        return userProfileRepository.save(existingProfile);
    }

    // Ensure that only admin can get all profiles
    @PreAuthorize("hasRole('ADMIN')")
    public java.util.List<UserProfile> getAllUserProfiles() {
        return userProfileRepository.findAll();
    }
        
}
