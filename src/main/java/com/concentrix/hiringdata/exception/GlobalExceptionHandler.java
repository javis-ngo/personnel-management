package com.concentrix.hiringdata.exception;

import com.concentrix.hiringdata.dto.common.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // Xử lý lỗi tùy chỉnh do ứng dụng định nghĩa
    @ExceptionHandler(CustomException.class)
    public Object handleCustomException(CustomException ex, HttpServletRequest request) {
        log.error("Custom Exception: {}", ex.getMessage(), ex);
        
        // Kiểm tra nếu là web request (HTML)
        if (isWebRequest(request)) {
            return handleWebError(ex, request);
        }
        
        // API request - trả về JSON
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
    public Object handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        log.error("Validation Exception: {}", ex.getMessage(), ex);
        
        List<ErrorResponse.FieldError> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(fieldError -> ErrorResponse.FieldError.builder()
                        .field(fieldError.getField())
                        .message(fieldError.getDefaultMessage())
                        .build())
                .toList();
        
        if (isWebRequest(request)) {
            return handleWebValidationError(ex, errors);
        }
        
        return buildErrorResponse(
                "400",
                HttpStatus.BAD_REQUEST,
                "Validation failed",
                errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public Object handleConstraintViolationException(ConstraintViolationException ex, HttpServletRequest request) {
        log.error("Constraint Violation Exception: {}", ex.getMessage(), ex);
        
        List<ErrorResponse.FieldError> errors = ex.getConstraintViolations()
                .stream()
                .map(violation -> ErrorResponse.FieldError.builder()
                        .field(violation.getPropertyPath().toString())
                        .message(violation.getMessage())
                        .build())
                .toList();
        
        if (isWebRequest(request)) {
            return handleWebValidationError(ex, errors);
        }
        
        return buildErrorResponse(
                "400",
                HttpStatus.BAD_REQUEST,
                "Validation error",
                errors);
    }

    // Xử lý lỗi chung cho web
    @ExceptionHandler(Exception.class)
    public ModelAndView handleGeneralException(Exception ex, HttpServletRequest request) {
        log.error("General Exception: {}", ex.getMessage(), ex);
        
        if (isWebRequest(request)) {
            ModelAndView modelAndView = new ModelAndView("error");
            modelAndView.addObject("status", 500);
            modelAndView.addObject("title", "Lỗi hệ thống");
            modelAndView.addObject("message", "Đã xảy ra lỗi không mong muốn. Vui lòng thử lại sau.");
            modelAndView.addObject("errorType", "error-type-500");
            modelAndView.addObject("pageTitle", "Lỗi hệ thống - Hiring Data Management");
            
            // Chỉ hiển thị chi tiết lỗi trong development
            if (isDevelopmentMode()) {
                modelAndView.addObject("details", ex.getMessage());
            }
            
            return modelAndView;
        }
        
        // API request
        return new ModelAndView("error");
    }

    // Kiểm tra nếu là web request
    private boolean isWebRequest(HttpServletRequest request) {
        String accept = request.getHeader("Accept");
        return accept != null && accept.contains(MediaType.TEXT_HTML_VALUE);
    }

    // Kiểm tra nếu đang trong development mode
    private boolean isDevelopmentMode() {
        String profile = System.getProperty("spring.profiles.active");
        return profile == null || profile.contains("dev") || profile.contains("development");
    }

    // Xử lý web error cho CustomException
    private ModelAndView handleWebError(CustomException ex, HttpServletRequest request) {
        ModelAndView modelAndView = new ModelAndView("error");
        
        HttpStatus status = ex.getStatus();
        modelAndView.addObject("status", status.value());
        modelAndView.addObject("title", getErrorTitle(status));
        modelAndView.addObject("message", ex.getErrorMessage());
        modelAndView.addObject("errorType", getErrorTypeClass(status));
        modelAndView.addObject("pageTitle", "Lỗi " + status.value() + " - Hiring Data Management");
        
        // Chỉ hiển thị chi tiết lỗi trong development
        if (isDevelopmentMode()) {
            modelAndView.addObject("details", ex.getMessage());
        }
        
        return modelAndView;
    }

    // Xử lý web validation error
    private ModelAndView handleWebValidationError(Exception ex, List<ErrorResponse.FieldError> errors) {
        ModelAndView modelAndView = new ModelAndView("error");
        
        modelAndView.addObject("status", 400);
        modelAndView.addObject("title", "Lỗi xác thực dữ liệu");
        modelAndView.addObject("message", "Dữ liệu nhập vào không hợp lệ. Vui lòng kiểm tra lại.");
        modelAndView.addObject("errorType", "error-type-400");
        modelAndView.addObject("pageTitle", "Lỗi xác thực - Hiring Data Management");
        
        // Chỉ hiển thị chi tiết lỗi trong development
        if (isDevelopmentMode()) {
            StringBuilder details = new StringBuilder("Validation errors:\n");
            errors.forEach(error -> details.append("- ").append(error.getField()).append(": ").append(error.getMessage()).append("\n"));
            modelAndView.addObject("details", details.toString());
        }
        
        return modelAndView;
    }

    // Lấy tiêu đề lỗi theo status code
    private String getErrorTitle(HttpStatus status) {
        return switch (status) {
            case UNAUTHORIZED -> "Không có quyền truy cập";
            case FORBIDDEN -> "Truy cập bị từ chối";
            case NOT_FOUND -> "Không tìm thấy";
            case BAD_REQUEST -> "Yêu cầu không hợp lệ";
            case INTERNAL_SERVER_ERROR -> "Lỗi hệ thống";
            default -> "Đã xảy ra lỗi";
        };
    }

    // Lấy CSS class cho error type
    private String getErrorTypeClass(HttpStatus status) {
        return switch (status) {
            case UNAUTHORIZED -> "error-type-401";
            case FORBIDDEN -> "error-type-403";
            case NOT_FOUND -> "error-type-404";
            case INTERNAL_SERVER_ERROR -> "error-type-500";
            default -> "error-type-500";
        };
    }
}
