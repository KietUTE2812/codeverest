package com.example.codeverest.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.codeverest.dto.ApiResponse;
import com.example.codeverest.dto.request.AuthenticationRequest;
import com.example.codeverest.dto.request.IntrospectRequest;
import com.example.codeverest.dto.response.AuthenticationResponse;
import com.example.codeverest.dto.response.IntrospectResponse;
import com.example.codeverest.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class AuthenticationController {
    AuthenticationService authenticationService;

    @PostMapping("/login")
    public ApiResponse<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        var response = authenticationService.authenticate(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .data(response)
                .success(true)
                .build();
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

    // @PostMapping("/logout")
    // public ResponseEntity<Void> logout(@RequestBody IntrospectRequest request) {
    //     authenticationService.logout(request);
    //     return ResponseEntity.ok().build();
    // }
}
