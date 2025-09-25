package com.example.codeverest.shared.configuration;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.AccessLevel;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.Transactional;

import com.example.codeverest.user.entity.Role;
import com.example.codeverest.user.entity.Permission;
import com.example.codeverest.user.entity.User;
import com.example.codeverest.user.repository.PermissionRepository;
import com.example.codeverest.user.repository.UserRepository;
import com.example.codeverest.user.repository.RoleRepository;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AppInitConfig {
    PasswordEncoder passwordEncoder;
    RoleRepository roleRepository;
    PermissionRepository permissionRepository;

    @Value("${app.default-admin-password}")
    @NonFinal
    String defaultAdminPassword;

    @Value("${app.default-admin-username}")
    @NonFinal
    String defaultAdminUsername;

    @Value("${app.default-admin-email}")
    @NonFinal
    String defaultAdminEmail;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository) {
        return args -> initAdmin(userRepository);
    }

    @Transactional
    void initAdmin(UserRepository userRepository) {
        if (userRepository.count() > 0) {
            return; // đã có user thì bỏ qua
        }

        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ADMIN").build()));

        Set<Permission> adminPermissions = Set.of(
                Permission.builder().name("USER_MANAGE").description("Use user management features").build(),
                Permission.builder().name("COURSE_MANAGE").description("Use course management features").build(),
                Permission.builder().name("PAYMENT_MANAGE").description("Use payment management features").build()
                // Thêm các quyền khác nếu cần
        );
        permissionRepository.saveAll(adminPermissions);

        adminRole.setPermissions(new HashSet<>(adminPermissions));
        roleRepository.save(adminRole);

        User adminUser = User.builder()
                .username(defaultAdminUsername)
                .email(defaultAdminEmail)
                .password(passwordEncoder.encode(defaultAdminPassword))
                .roles(List.of(adminRole))
                .isVerified(true)
                .fullName("Codeverest")
                .build();

        userRepository.save(adminUser);
    }
}
