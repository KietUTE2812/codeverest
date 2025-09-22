package com.example.codeverest.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.codeverest.dto.request.CreateUserRequest;
import com.example.codeverest.dto.request.UpdateUserRequest;
import com.example.codeverest.dto.response.UserResponse;
import com.example.codeverest.entity.Role;
import com.example.codeverest.entity.User;
import com.example.codeverest.enums.ErrorCode;
import com.example.codeverest.exception.AppException;
import com.example.codeverest.mapper.UserMapper;
import com.example.codeverest.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import jakarta.transaction.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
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
            throw new AppException(ErrorCode.UNCATCH_EXCEPTION);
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
}
