package com.example.codeverest.exception;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.codeverest.dto.ApiResponse;
import com.example.codeverest.enums.ErrorCode;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class) // Bắt lỗi AppException
    @ResponseBody
    public ResponseEntity<Object> handleAppException(AppException ex) {
        ErrorCode errorCode = ex.getErrorCode();
        ApiResponse<Object> response = ApiResponse.builder()
                .success(false)
                .errors(Map.of("code", errorCode.getCode(), "message", errorCode.getMessage()))
                .build();   
        return ResponseEntity.status(errorCode.getStatusCode())
                .body(response);
    }
}
