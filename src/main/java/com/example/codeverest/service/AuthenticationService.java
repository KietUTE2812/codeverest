package com.example.codeverest.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.codeverest.dto.request.AuthenticationRequest;
import com.example.codeverest.dto.request.IntrospectRequest;
import com.example.codeverest.dto.response.AuthenticationResponse;
import com.example.codeverest.dto.response.IntrospectResponse;
import com.example.codeverest.entity.User;
import com.example.codeverest.enums.ErrorCode;
import com.example.codeverest.exception.AppException;
import com.example.codeverest.repository.InvalidatedTokenRepository;
import com.example.codeverest.repository.RefreshTokenRepository;
import com.example.codeverest.repository.UserRepository;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import java.util.Date;
import java.util.StringJoiner;
import java.util.UUID;
import org.springframework.util.CollectionUtils;
import com.nimbusds.jose.Payload;
import com.example.codeverest.dto.request.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;

import java.text.ParseException;

@Slf4j
@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)

public class AuthenticationService {

    @NonFinal
    @Value("${jwt.secretkey}")
    String secretkey;

    @NonFinal
    @Value("${jwt.valid-duration}")
    Long VALID_DURATION;

    @NonFinal
    @Value("${jwt.refreshable-duration}")
    Long REFRESHABLE_DURATION;

    InvalidatedTokenRepository invalidatedTokenRepository;
    UserRepository userRepository;
    RefreshTokenRepository refreshTokenRepository;

    public AuthenticationResponse authenticate(AuthenticationRequest request, HttpServletRequest httpServletRequest) { // Xác thực người dùng (Đăng nhập)
        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        // Password verification logic should be here (e.g., using BCrypt)
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }
        // Generate token logic should be here (e.g., JWT)
        String token = generateToken(user, false);
        String refreshToken = generateToken(user, true);
        log.info("Generated refresh token: {}", refreshToken);
        saveRefreshToken(refreshToken, user, false, httpServletRequest.getHeader("User-Agent"), getClientIp(httpServletRequest));
        return AuthenticationResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .authenticated(true)
                .build();
    }

    public AuthenticationResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new AppException(ErrorCode.USERNAME_ALREADY_EXISTS);
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        User newUser = User.builder()
                .username(request.getUsername())
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        userRepository.save(newUser);
        String token = generateToken(newUser, false);
        String refreshToken = generateToken(newUser, true);
        saveRefreshToken(refreshToken, newUser, false, "N/A", "N/A");
        return AuthenticationResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .authenticated(true)
                .build();
    }

    public boolean logout(String refreshToken) throws ParseException, JOSEException {
        if (refreshToken != null && !refreshToken.isEmpty()) {
            var storedRefreshToken = refreshTokenRepository.findByToken(refreshToken);
            storedRefreshToken.ifPresent(rt -> {
                rt.setIsRevoked(true);
                refreshTokenRepository.save(rt);
            });
        }
        return true;
    }

    public AuthenticationResponse refreshToken(String refreshToken, HttpServletRequest httpServletRequest) throws ParseException, JOSEException {
        // Verify the refresh token (UUID)
        var storedRefreshToken = refreshTokenRepository.findByToken(refreshToken);
        if (storedRefreshToken.isEmpty() || storedRefreshToken.get().getIsRevoked() || storedRefreshToken.get().getExpirationDate().isBefore(Instant.now())) {
            throw new AppException(ErrorCode.REFRESH_TOKEN_INVALID);
        }
        User user = storedRefreshToken.get().getUser();

        // Revoke the old refresh token
        storedRefreshToken.get().setIsRevoked(true);
        refreshTokenRepository.save(storedRefreshToken.get());

        // Generate new tokens
        String newToken = generateToken(user, false);
        String newRefreshToken = generateToken(user, true);
        saveRefreshToken(newRefreshToken, user, false, httpServletRequest.getHeader("User-Agent"), getClientIp(httpServletRequest));
        
        return AuthenticationResponse.builder()
                .token(newToken)
                .refreshToken(newRefreshToken)
                .authenticated(true)
                .build();
    }

    private String generateToken(User user, boolean isRefresh) {

        if (isRefresh) {
            UUID refreshTokenId = UUID.randomUUID();
            return refreshTokenId.toString();
        }

        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .issuer("codeverest.io.vn")
                .claim("userId", user.getId())
                .claim("scope", buildScope(user))
                .issueTime(new Date())
                .jwtID(UUID.randomUUID().toString())
                .expirationTime(Date.from(Instant.now().plus(VALID_DURATION, ChronoUnit.SECONDS)))
                .build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(header, payload);
        try {
            jwsObject.sign(new MACSigner(secretkey.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            log.error("JWT generation failed: ", e);
            throw new RuntimeException(e);
        }
    }
    
    private SignedJWT verifyToken(String token, boolean isRefresh) throws ParseException, JOSEException {
        SignedJWT signedJWT = SignedJWT.parse(token);
        JWSVerifier verifier = new MACVerifier(secretkey);
        if (!signedJWT.verify(verifier)) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        Date expirationDate = (isRefresh)
                ? Date.from(signedJWT
                        .getJWTClaimsSet()
                        .getIssueTime()
                        .toInstant()
                        .plus(REFRESHABLE_DURATION, ChronoUnit.SECONDS))
                : signedJWT.getJWTClaimsSet().getExpirationTime();
        if (expirationDate.before(new Date())) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        if (invalidatedTokenRepository.existsById(signedJWT.getJWTClaimsSet().getJWTID())) {
            throw new AppException(ErrorCode.UNAUTHENTICATED);
        }
        return signedJWT;
    }

    private void saveRefreshToken(String token, User user, Boolean isRevoked, String userAgent, String ipAddress) {
        refreshTokenRepository.save(
                com.example.codeverest.entity.RefreshToken.builder()
                        .token(token)
                        .user(user)
                        .expirationDate(Instant.now().plus(REFRESHABLE_DURATION, ChronoUnit.MILLIS))
                        .isRevoked(isRevoked)
                        .userAgent(userAgent)
                        .createdByIp(ipAddress)
                        .build());
    }

    private String getClientIp(HttpServletRequest request) {
        String xfHeader = request.getHeader("X-Forwarded-For");
        if (xfHeader == null) {
            return request.getRemoteAddr();
        }
        return xfHeader.split(",")[0];
    }

    public IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException {
        var token = request.getToken();

        // // Check token validity
        // var isLoggedOut = invalidatedTokenRepository.existsById(
        //         SignedJWT.parse(token).getJWTClaimsSet().getJWTID());

        // if (isLoggedOut) {
        //     return IntrospectResponse.builder().valid(false).build();
        // }

         // Verify token signature and expiration
        try {
            verifyToken(token, false);
        } catch (AppException e) {
            return IntrospectResponse.builder().valid(false).build();
        }
        return IntrospectResponse.builder().valid(true).build();
    }

    private String buildScope(User user) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        if (!CollectionUtils.isEmpty(user.getRoles())) {
            user.getRoles().forEach(role -> {
                stringJoiner.add("ROLE_" + role.getName());
                if (!CollectionUtils.isEmpty(role.getPermissions())) {
                    role.getPermissions().forEach(permission -> {
                        stringJoiner.add(permission.getName());
                    });
                }
            });
        }
        return stringJoiner.toString();
    }
}
