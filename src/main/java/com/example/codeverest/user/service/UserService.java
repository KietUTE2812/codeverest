package com.example.codeverest.user.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.codeverest.user.dto.request.CreateUserRequest;
import com.example.codeverest.user.dto.request.UpdateUserRequest;
import com.example.codeverest.user.dto.response.UserResponse;
import com.example.codeverest.user.entity.Role;
import com.example.codeverest.user.entity.User;
import com.example.codeverest.user.mapper.UserMapper;
import com.example.codeverest.user.repository.UserRepository;
import com.example.codeverest.shared.enums.ErrorCode;
import com.example.codeverest.shared.exception.AppException;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import jakarta.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class UserService {

    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;

    public boolean isUsernameTaken(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean isEmailTaken(String email) {
        return userRepository.existsByEmail(email);
    }

    @Transactional
    public UserResponse createUser (CreateUserRequest request) {
        var user = userMapper.toUser(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(List.of(Role.builder().name("USER").build()));
        try {
            user = userRepository.save(user);
        } catch (Exception e) {
            return null;
        }
        return userMapper.toUserResponse(user);
    }   

    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return null;
        }
        return userMapper.toUserResponse(user);
    }

    @Transactional
    public UserResponse updateUser (UpdateUserRequest request, String userId) {
        var user = userRepository.findById(userId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        userMapper.updateUser(request, user);
        try {
            user = userRepository.save(user);
        } catch (Exception e) {
            throw new AppException(ErrorCode.UNCATEGORIZED_EXCEPTION);
        }
        return userMapper.toUserResponse(user);
    }

    public UserResponse getUserById(String userId) {
        var user = userRepository.findById(userId).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        return userMapper.toUserResponse(user);
    }

    public List<UserResponse> searchUsers(String query) {
        List<User> users = userRepository.findByUsernameContainingIgnoreCaseOrEmailContainingIgnoreCase(query, query).orElseThrow(() ->new AppException(ErrorCode.USER_NOT_FOUND));
        return users.stream().map(userMapper::toUserResponse).toList();
    }

    public UserResponse getCurrentUser() {
        var context = SecurityContextHolder.getContext();// Get the security context
        var authentication = context.getAuthentication(); // Get the authentication object
        var username = authentication.getName(); // Get the principal (the logged-in user)

        var user = userRepository.findByUsernameWithProfile(username).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        var userResponse = userMapper.toUserResponse(user);
        return userResponse;
    }
}
