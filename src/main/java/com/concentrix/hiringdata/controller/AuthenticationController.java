package com.concentrix.hiringdata.controller;

import com.concentrix.hiringdata.dto.common.ApiResponse;
import com.concentrix.hiringdata.dto.request.ChangePasswordRequest;
import com.concentrix.hiringdata.dto.request.LoginRequest;
import com.concentrix.hiringdata.dto.response.LoginResponse;
import com.concentrix.hiringdata.service.IAuthenticationService;
import com.nimbusds.jose.JOSEException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    IAuthenticationService IAuthenticationService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest loginRequest,
            HttpServletResponse httpServletResponse) {

        LoginResponse loginResponse = IAuthenticationService.login(loginRequest, httpServletResponse);
        // Set token vào cookie
        String token = loginResponse.getToken();
        if (token != null) {
            token = token.trim();
            if (token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            Cookie cookie = new Cookie("access_token", token);
            cookie.setHttpOnly(true);
            cookie.setPath("/");
            cookie.setMaxAge(24 * 60 * 60);
//                        cookie.setSecure(true);
            httpServletResponse.addCookie(cookie);
        }

        ApiResponse<LoginResponse> response = ApiResponse.<LoginResponse>builder()
                .message("Login successful")
                .data(loginResponse)
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(HttpServletResponse httpServletResponse,
                                                    HttpServletRequest httpServletRequest)
            throws ParseException, JOSEException {
        IAuthenticationService.logout(httpServletRequest, httpServletResponse);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .message("Logout successful")
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @Valid @RequestBody ChangePasswordRequest changePasswordRequest,
            HttpServletRequest httpServletRequest) {
        IAuthenticationService.changePassword(changePasswordRequest);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .message("Change password successful")
                .build();
        return ResponseEntity.ok(response);
    }
}
