package com.concentrix.hiringdata.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    COOKIE_NOT_FOUND(12000, HttpStatus.UNAUTHORIZED, "Cookie '{}' not found"),

    // Password
    PASSWORD_INCORRECT(10400, HttpStatus.UNAUTHORIZED, "Password incorrect"),
    CONFIRM_PASSWORD_NOT_MATCH(10401, HttpStatus.BAD_REQUEST, "Confirm password does not match"),
    CURRENT_PASSWORD_INCORRECT(10402, HttpStatus.BAD_REQUEST, "Current password incorrect"),
    UNAUTHORIZED(10403, HttpStatus.FORBIDDEN, "You do not have permission"),
    UNAUTHENTICATED(10404, HttpStatus.UNAUTHORIZED, "Unauthenticated"),

    // JWT-specific errors
    JWT_PARSE_ERROR(12200, HttpStatus.BAD_REQUEST, "Failed to parse JWT"),
    JWT_SIGN_ERROR(12201, HttpStatus.INTERNAL_SERVER_ERROR, "Failed to sign JWT"),
    JWT_VERIFY_ERROR(12202, HttpStatus.UNAUTHORIZED, "Failed to verify JWT"),
    JWT_ISSUER_INVALID(12203, HttpStatus.UNAUTHORIZED, "JWT issuer is invalid"),
    JWT_AUDIENCE_INVALID(12204, HttpStatus.UNAUTHORIZED, "JWT audience is invalid"),
    JWT_CLAIM_INVALID(12205, HttpStatus.BAD_REQUEST, "JWT claim '{}' is invalid"),


    // Token-related errors
    TOKEN_EXPIRED(12101, HttpStatus.UNAUTHORIZED, "Token has expired"),
    TOKEN_SIGNATURE_INVALID(12102, HttpStatus.UNAUTHORIZED, "Token signature is invalid"),
    TOKEN_ALREADY_INVALIDATED(12103, HttpStatus.UNAUTHORIZED, "Token has already been invalidated"),

    // Account entity errors
    ACCOUNT_NOT_FOUND(20401, HttpStatus.BAD_REQUEST, "Account with ID '{}' not found"),
    ACCOUNT_ALREADY_EXISTS(20402, HttpStatus.BAD_REQUEST, "Account with username '{}' already exists"),
    ACCOUNT_NAME_ALREADY_EXISTS(20403, HttpStatus.BAD_REQUEST, "Account with name '{}' already exists"),
    ACCOUNT_CODE_ALREADY_EXISTS(20404, HttpStatus.BAD_REQUEST, "Account with code '{}' already exists"),
    ACCOUNT_NAME_NOT_FOUND(20405, HttpStatus.BAD_REQUEST, "Account with name '{}' not found"),
    EMAIL_NOT_FOUND(20406, HttpStatus.NOT_FOUND, "Email not found"),
    ;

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

}
