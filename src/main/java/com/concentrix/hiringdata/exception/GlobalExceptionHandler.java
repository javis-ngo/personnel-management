package com.concentrix.hiringdata.exception;


import com.concentrix.hiringdata.dto.common.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // Xử lý lỗi tùy chỉnh do ứng dụng định nghĩa
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException ex) {
        log.error("Custom Exception: {}", ex.getMessage(), ex);
        return buildErrorResponse(
                String.valueOf(ex.getErrorCode().getCode()),
                ex.getStatus(),
                ex.getErrorMessage(),
                null);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(String code, HttpStatus status, String message,
                                                             List<ErrorResponse.FieldError> errors) {
        ErrorResponse response = ErrorResponse.of(code, status, message, errors);
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        log.error("Validation Exception: {}", ex.getMessage(), ex);
        List<ErrorResponse.FieldError> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(fieldError -> ErrorResponse.FieldError.builder()
                        .field(fieldError.getField())
                        .message(fieldError.getDefaultMessage())
                        .build())
                .toList();
        return buildErrorResponse(
                "400",
                HttpStatus.BAD_REQUEST,
                "Validation failed",
                errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolationException(ConstraintViolationException ex) {
        log.error("Constraint Violation Exception: {}", ex.getMessage(), ex);
        List<ErrorResponse.FieldError> errors = ex.getConstraintViolations()
                .stream()
                .map(violation -> ErrorResponse.FieldError.builder()
                        .field(violation.getPropertyPath().toString())
                        .message(violation.getMessage())
                        .build())
                .toList();
        return buildErrorResponse(
                "400",
                HttpStatus.BAD_REQUEST,
                "Validation error",
                errors);
    }
}
