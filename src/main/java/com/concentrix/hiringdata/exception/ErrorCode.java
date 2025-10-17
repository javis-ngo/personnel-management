package com.concentrix.hiringdata.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Centralized error codes for the Hiring Data Management System
 * Organized by business domains with consistent numbering scheme:
 * 
 * 1xxx - System/Infrastructure errors
 * 2xxx - Authentication & Authorization errors  
 * 3xxx - Data Management errors
 * 4xxx - File Processing errors
 * 5xxx - Validation errors
 */
@Getter
public enum ErrorCode {

    // ==================== SYSTEM/INFRASTRUCTURE ERRORS (1xxx) ====================
    INTERNAL_SERVER_ERROR(1000, HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error occurred"),
    SERVICE_UNAVAILABLE(1001, HttpStatus.SERVICE_UNAVAILABLE, "Service temporarily unavailable"),
    INVALID_REQUEST_FORMAT(1002, HttpStatus.BAD_REQUEST, "Invalid request format"),
    RESOURCE_NOT_FOUND(1003, HttpStatus.NOT_FOUND, "Resource not found"),
    OPERATION_NOT_SUPPORTED(1004, HttpStatus.METHOD_NOT_ALLOWED, "Operation not supported"),

    // ==================== AUTHENTICATION & AUTHORIZATION ERRORS (2xxx) ====================
    
    // General Auth Errors (2000-2099)
    UNAUTHENTICATED(2000, HttpStatus.UNAUTHORIZED, "Authentication required"),
    UNAUTHORIZED(2001, HttpStatus.FORBIDDEN, "Insufficient permissions"),
    ACCESS_DENIED(2002, HttpStatus.FORBIDDEN, "Access denied"),
    
    // Account Management (2100-2199)
    ACCOUNT_NOT_FOUND(2100, HttpStatus.NOT_FOUND, "Account with ID '{}' not found"),
    ACCOUNT_ALREADY_EXISTS(2101, HttpStatus.CONFLICT, "Account with username '{}' already exists"),
    ACCOUNT_NAME_ALREADY_EXISTS(2102, HttpStatus.CONFLICT, "Account with name '{}' already exists"),
    ACCOUNT_CODE_ALREADY_EXISTS(2103, HttpStatus.CONFLICT, "Account with code '{}' already exists"),
    ACCOUNT_NAME_NOT_FOUND(2104, HttpStatus.NOT_FOUND, "Account with name '{}' not found"),
    ACCOUNT_INACTIVE(2105, HttpStatus.FORBIDDEN, "Account is inactive"),
    ACCOUNT_LOCKED(2106, HttpStatus.FORBIDDEN, "Account is locked"),
    
    // Password Management (2200-2299)
    PASSWORD_INCORRECT(2200, HttpStatus.UNAUTHORIZED, "Password is incorrect"),
    CONFIRM_PASSWORD_NOT_MATCH(2201, HttpStatus.BAD_REQUEST, "Confirm password does not match"),
    CURRENT_PASSWORD_INCORRECT(2202, HttpStatus.BAD_REQUEST, "Current password is incorrect"),
    PASSWORD_TOO_WEAK(2203, HttpStatus.BAD_REQUEST, "Password does not meet security requirements"),
    PASSWORD_EXPIRED(2204, HttpStatus.UNAUTHORIZED, "Password has expired"),
    
    // JWT/Token Management (2300-2399)
    JWT_PARSE_ERROR(2300, HttpStatus.BAD_REQUEST, "Failed to parse JWT token"),
    JWT_SIGN_ERROR(2301, HttpStatus.INTERNAL_SERVER_ERROR, "Failed to sign JWT token"),
    JWT_VERIFY_ERROR(2302, HttpStatus.UNAUTHORIZED, "Failed to verify JWT token"),
    JWT_ISSUER_INVALID(2303, HttpStatus.UNAUTHORIZED, "JWT issuer is invalid"),
    JWT_AUDIENCE_INVALID(2304, HttpStatus.UNAUTHORIZED, "JWT audience is invalid"),
    JWT_CLAIM_INVALID(2305, HttpStatus.BAD_REQUEST, "JWT claim '{}' is invalid"),
    TOKEN_EXPIRED(2306, HttpStatus.UNAUTHORIZED, "Token has expired"),
    TOKEN_SIGNATURE_INVALID(2307, HttpStatus.UNAUTHORIZED, "Token signature is invalid"),
    TOKEN_ALREADY_INVALIDATED(2308, HttpStatus.UNAUTHORIZED, "Token has already been invalidated"),
    REFRESH_TOKEN_NOT_FOUND(2309, HttpStatus.UNAUTHORIZED, "Refresh token not found"),
    COOKIE_NOT_FOUND(2310, HttpStatus.UNAUTHORIZED, "Cookie '{}' not found"),
    
    // Email Management (2400-2499)
    EMAIL_NOT_FOUND(2400, HttpStatus.NOT_FOUND, "Email not found"),
    EMAIL_ALREADY_EXISTS(2401, HttpStatus.CONFLICT, "Email '{}' already exists"),
    EMAIL_SEND_FAILED(2402, HttpStatus.INTERNAL_SERVER_ERROR, "Failed to send email"),

    // ==================== DATA MANAGEMENT ERRORS (3xxx) ====================
    
    // General Data Errors (3000-3099)
    DATA_NOT_FOUND(3000, HttpStatus.NOT_FOUND, "Data not found"),
    DATA_ALREADY_EXISTS(3001, HttpStatus.CONFLICT, "Data already exists"),
    DATA_VALIDATION_FAILED(3002, HttpStatus.BAD_REQUEST, "Data validation failed"),
    DATA_INTEGRITY_VIOLATION(3003, HttpStatus.CONFLICT, "Data integrity violation"),
    
    // LineupData Management (3100-3199)
    LINEUP_DATA_NOT_FOUND(3100, HttpStatus.NOT_FOUND, "Lineup data with national ID '{}' not found"),
    LINEUP_DATA_ALREADY_EXISTS(3101, HttpStatus.CONFLICT, "Lineup data with national ID '{}' already exists"),
    LINEUP_DATA_INVALID(3102, HttpStatus.BAD_REQUEST, "Lineup data is invalid"),
    
    // WorkdayData Management (3200-3299)
    WORKDAY_DATA_NOT_FOUND(3200, HttpStatus.NOT_FOUND, "Workday data with employee ID '{}' not found"),
    WORKDAY_DATA_ALREADY_EXISTS(3201, HttpStatus.CONFLICT, "Workday data with employee ID '{}' already exists"),
    WORKDAY_DATA_INVALID(3202, HttpStatus.BAD_REQUEST, "Workday data is invalid"),
    
    // HrSubmission Management (3300-3399)
    HR_SUBMISSION_NOT_FOUND(3300, HttpStatus.NOT_FOUND, "HR submission with ID '{}' not found"),
    HR_SUBMISSION_ALREADY_EXISTS(3301, HttpStatus.CONFLICT, "HR submission already exists"),
    HR_SUBMISSION_INVALID(3302, HttpStatus.BAD_REQUEST, "HR submission data is invalid"),
    HR_SUBMISSION_MISSING_RELATED_DATA(3303, HttpStatus.BAD_REQUEST, "Missing related data: {}"),
    
    // PsSubmission Management (3400-3499)
    PS_SUBMISSION_NOT_FOUND(3400, HttpStatus.NOT_FOUND, "PS submission with ID '{}' not found"),
    PS_SUBMISSION_ALREADY_EXISTS(3401, HttpStatus.CONFLICT, "PS submission already exists"),
    PS_SUBMISSION_INVALID(3402, HttpStatus.BAD_REQUEST, "PS submission data is invalid"),

    // ==================== FILE PROCESSING ERRORS (4xxx) ====================
    
    // General File Errors (4000-4099)
    FILE_NOT_FOUND(4000, HttpStatus.NOT_FOUND, "File not found"),
    FILE_TOO_LARGE(4001, HttpStatus.PAYLOAD_TOO_LARGE, "File size exceeds limit"),
    FILE_TYPE_NOT_SUPPORTED(4002, HttpStatus.UNSUPPORTED_MEDIA_TYPE, "File type '{}' not supported"),
    FILE_CORRUPTED(4003, HttpStatus.BAD_REQUEST, "File is corrupted"),
    
    // Excel Processing (4100-4199)
    EXCEL_FILE_INVALID(4100, HttpStatus.BAD_REQUEST, "Excel file '{}' is invalid or corrupted"),
    EXCEL_FORMAT_INVALID(4101, HttpStatus.BAD_REQUEST, "Excel format is invalid"),
    EXCEL_HEADER_MISSING(4102, HttpStatus.BAD_REQUEST, "Required Excel headers are missing"),
    EXCEL_DATA_INVALID(4103, HttpStatus.BAD_REQUEST, "Excel data validation failed"),
    EXCEL_IMPORT_FAILED(4104, HttpStatus.INTERNAL_SERVER_ERROR, "Excel import failed"),
    EXCEL_EXPORT_FAILED(4105, HttpStatus.INTERNAL_SERVER_ERROR, "Excel export failed"),
    
    // File Upload/Download (4200-4299)
    FILE_UPLOAD_FAILED(4200, HttpStatus.INTERNAL_SERVER_ERROR, "File upload failed"),
    FILE_DOWNLOAD_FAILED(4201, HttpStatus.INTERNAL_SERVER_ERROR, "File download failed"),
    FILE_PROCESSING_FAILED(4202, HttpStatus.INTERNAL_SERVER_ERROR, "File processing failed"),

    // ==================== VALIDATION ERRORS (5xxx) ====================
    
    // General Validation (5000-5099)
    VALIDATION_FAILED(5000, HttpStatus.BAD_REQUEST, "Validation failed"),
    REQUIRED_FIELD_MISSING(5001, HttpStatus.BAD_REQUEST, "Required field '{}' is missing"),
    INVALID_FIELD_FORMAT(5002, HttpStatus.BAD_REQUEST, "Invalid format for field '{}'"),
    FIELD_TOO_LONG(5003, HttpStatus.BAD_REQUEST, "Field '{}' exceeds maximum length"),
    FIELD_TOO_SHORT(5004, HttpStatus.BAD_REQUEST, "Field '{}' is below minimum length"),
    
    // Business Logic Validation (5100-5199)
    BUSINESS_RULE_VIOLATION(5100, HttpStatus.BAD_REQUEST, "Business rule violation: {}"),
    INVALID_DATE_RANGE(5101, HttpStatus.BAD_REQUEST, "Invalid date range"),
    INVALID_AMOUNT(5102, HttpStatus.BAD_REQUEST, "Invalid amount value"),
    INVALID_STATUS_TRANSITION(5103, HttpStatus.BAD_REQUEST, "Invalid status transition");

    private final int code;
    private final HttpStatus status;
    private final String messageTemplate;

    ErrorCode(int code, HttpStatus status, String messageTemplate) {
        this.code = code;
        this.status = status;
        this.messageTemplate = messageTemplate;
    }

    public String formatMessage(Object... args) {
        return String.format(messageTemplate.replace("{}", "%s"), args);
    }

    /**
     * Get error code by business domain
     */
    public static ErrorCode[] getByDomain(String domain) {
        return switch (domain.toLowerCase()) {
            case "auth", "authentication" -> new ErrorCode[]{
                UNAUTHENTICATED, UNAUTHORIZED, ACCESS_DENIED,
                ACCOUNT_NOT_FOUND, ACCOUNT_ALREADY_EXISTS, ACCOUNT_INACTIVE,
                PASSWORD_INCORRECT, CONFIRM_PASSWORD_NOT_MATCH,
                JWT_PARSE_ERROR, JWT_VERIFY_ERROR, TOKEN_EXPIRED
            };
            case "data" -> new ErrorCode[]{
                DATA_NOT_FOUND, DATA_ALREADY_EXISTS, DATA_VALIDATION_FAILED,
                LINEUP_DATA_NOT_FOUND, WORKDAY_DATA_NOT_FOUND,
                HR_SUBMISSION_NOT_FOUND, PS_SUBMISSION_NOT_FOUND
            };
            case "file" -> new ErrorCode[]{
                FILE_NOT_FOUND, FILE_TOO_LARGE, FILE_TYPE_NOT_SUPPORTED,
                EXCEL_FILE_INVALID, EXCEL_FORMAT_INVALID, EXCEL_IMPORT_FAILED
            };
            case "validation" -> new ErrorCode[]{
                VALIDATION_FAILED, REQUIRED_FIELD_MISSING, INVALID_FIELD_FORMAT,
                BUSINESS_RULE_VIOLATION, INVALID_DATE_RANGE
            };
            default -> new ErrorCode[]{INTERNAL_SERVER_ERROR};
        };
    }
}