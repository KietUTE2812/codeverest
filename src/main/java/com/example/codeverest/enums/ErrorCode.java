package com.example.codeverest.enums;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public enum ErrorCode {
    UNCATCH_EXCEPTION(1000, "Uncatch exception", HttpStatus.INTERNAL_SERVER_ERROR),
    USER_NOT_FOUND(1001, "User not found", HttpStatus.NOT_FOUND),
    PASSWORD_PATTERN_INVALID(1002, "Password pattern is invalid", HttpStatus.BAD_REQUEST),
    EMAIL_INVALID(1003, "Email is invalid", HttpStatus.BAD_REQUEST),
    USERNAME_SIZE_INVALID(1004, "Username size must be between {min} and {max} characters", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1005, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    INVALID_CREDENTIALS(1006, "Invalid credentials", HttpStatus.UNAUTHORIZED),
    ROLE_NOT_FOUND(2001, "Role not found", HttpStatus.NOT_FOUND),
    ROLE_EXISTED(2002, "Role existed", HttpStatus.BAD_REQUEST),
    PERMISSION_NOT_FOUND(3001, "Permission not found", HttpStatus.NOT_FOUND),
    PERMISSION_EXISTED(3002, "Permission existed", HttpStatus.BAD_REQUEST),
    USERNAME_ALREADY_EXISTS(4001, "Username already exists", HttpStatus.BAD_REQUEST),
    EMAIL_ALREADY_EXISTS(4002, "Email already exists", HttpStatus.BAD_REQUEST),
    REFRESH_TOKEN_INVALID(5001, "Refresh token is invalid or expired", HttpStatus.UNAUTHORIZED),
    EMAIL_SENDING_FAILED(6001, "Failed to send email", HttpStatus.INTERNAL_SERVER_ERROR),
    VERIFICATION_CODE_INVALID(7001, "Verification code is invalid or expired", HttpStatus.BAD_REQUEST),
    ACCOUNT_NOT_VERIFIED(7002, "Account is not verified", HttpStatus.FORBIDDEN),
    VERIFICATION_TOKEN_INVALID(7003, "Verification token is invalid", HttpStatus.BAD_REQUEST),
    VERIFICATION_TOKEN_EXPIRED(7004, "Verification token has expired", HttpStatus.BAD_REQUEST),
    ACCOUNT_ALREADY_VERIFIED(7005, "Account is already verified", HttpStatus.BAD_REQUEST),
    RESET_PASSWORD_TOKEN_INVALID(8001, "Reset password token is invalid", HttpStatus.BAD_REQUEST),
    RESET_PASSWORD_TOKEN_EXPIRED(8002, "Reset password token has expired", HttpStatus.BAD_REQUEST)
    ;
    private int code;
    private String message;
    private HttpStatus statusCode;

    ErrorCode(int code, String message, HttpStatus statusCode) {
        this.message = message;
        this.code = code;
        this.statusCode = statusCode;
    }
}
