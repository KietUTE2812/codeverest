package com.example.codeverest.profile;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.codeverest.profile.dto.CreateProfileRequest;
import com.example.codeverest.profile.dto.UpdateProfileRequest;
import com.example.codeverest.profile.entity.UserProfile;
import com.example.codeverest.profile.service.UserProfileService;
import com.example.codeverest.shared.dto.ApiResponse;
import lombok.experimental.FieldDefaults;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/profiles")
public class UserProfileController {

    UserProfileService userProfileService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserProfile(@PathVariable String id) {
        UserProfile profile = userProfileService.getUserProfileById(id);
        return ResponseEntity.ok(ApiResponse.<UserProfile>builder()
                .data(profile)
                .success(true)
                .build());
    }

    @PostMapping("/")
    public ResponseEntity<ApiResponse<UserProfile>> createUserProfile(@RequestBody CreateProfileRequest request) {
        var profile = userProfileService.createUserProfile(request);
        return ResponseEntity.ok(ApiResponse.<UserProfile>builder()
                .data(profile)
                .success(true)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUserProfile(@PathVariable String id, @RequestBody UpdateProfileRequest request) {
        var profile = userProfileService.updateUserProfile(id, request);
        return ResponseEntity.ok(ApiResponse.<UserProfile>builder()
                .data(profile)
                .success(true)
                .build());
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUserProfiles() {
        List<UserProfile> profiles = userProfileService.getAllUserProfiles();
        return ResponseEntity.ok(ApiResponse.<List<UserProfile>>builder()
                .data(profiles)
                .success(true)
                .build());
    }
    
}
