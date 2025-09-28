package com.concentrix.hiringdata.controller;

import com.concentrix.hiringdata.exception.CustomException;
import com.concentrix.hiringdata.exception.ErrorCode;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/test")
public class TestErrorController {

    @GetMapping("/error/401")
    public String test401() {
        throw new CustomException(ErrorCode.UNAUTHORIZED);
    }

    @GetMapping("/error/403")
    public String test403() {
        throw new CustomException(ErrorCode.UNAUTHENTICATED);
    }

    @GetMapping("/error/404")
    public String test404() {
        throw new CustomException(ErrorCode.EMAIL_NOT_FOUND, "test@example.com");
    }

    @GetMapping("/error/500")
    public String test500() {
        throw new RuntimeException("Test internal server error");
    }

    @GetMapping("/error/validation")
    public String testValidation() {
        throw new IllegalArgumentException("Test validation error");
    }
}
