package com.example.codeverest.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.ParseException;
import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.codeverest.dto.ApiResponse;
import com.example.codeverest.dto.request.AuthenticationRequest;
import com.example.codeverest.dto.request.IntrospectRequest;
import com.example.codeverest.dto.response.AuthenticationResponse;
import com.example.codeverest.dto.response.IntrospectResponse;
import com.example.codeverest.service.AuthenticationService;
import com.example.codeverest.util.CookieUtil;
import com.nimbusds.jose.JOSEException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import com.example.codeverest.dto.request.RegisterRequest;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;

    CookieUtil cookieUtil;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> login(@RequestBody AuthenticationRequest bodyRequest, HttpServletRequest httpServletRequest) {
        var response = authenticationService.authenticate(bodyRequest, httpServletRequest);
        var cookie = cookieUtil.createRefreshTokenCookie(response.getRefreshToken());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(ApiResponse.<AuthenticationResponse>builder()
                        .data(AuthenticationResponse.builder()
                                .token(response.getToken())
                                .authenticated(true)
                                .build())
                        .success(true)
                        .build());
    }

    @PostMapping("/introspect")
    public ApiResponse<IntrospectResponse> introspect(@RequestBody IntrospectRequest request) 
        throws ParseException, JOSEException {
        var response = authenticationService.introspect(request);
        return ApiResponse.<IntrospectResponse>builder()
                .data(response)
                .success(true)
                .build();   
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Boolean>> logout(HttpServletRequest httpServletRequest, 
    @CookieValue(value = CookieUtil.REFRESH_TOKEN_COOKIE_NAME, required = false) String refreshToken) 
    throws ParseException, JOSEException {
        var response = authenticationService.logout(refreshToken);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookieUtil.deleteRefreshTokenCookie().toString())
                .body(ApiResponse.<Boolean>builder()
                        .data(response)
                        .success(true)
                        .build());
    }

    @PostMapping("/register")
    public ApiResponse<AuthenticationResponse> register(@RequestBody RegisterRequest request) {
        var response = authenticationService.register(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .data(response)
                .success(true)
                .build();
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> refreshToken(HttpServletRequest httpServletRequest, 
    @CookieValue(value = CookieUtil.REFRESH_TOKEN_COOKIE_NAME, required = false) String refreshToken) 
    throws ParseException, JOSEException {
        var response = authenticationService.refreshToken(refreshToken, httpServletRequest);
        var cookie = cookieUtil.createRefreshTokenCookie(response.getRefreshToken());
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(ApiResponse.<AuthenticationResponse>builder()
                        .data(AuthenticationResponse.builder()
                                .token(response.getToken())
                                .authenticated(true)
                                .build())
                        .success(true)
                        .build());
    }
    

}
