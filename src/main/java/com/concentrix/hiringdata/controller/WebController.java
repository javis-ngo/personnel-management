package com.concentrix.hiringdata.controller;

import com.concentrix.hiringdata.dto.request.LoginRequest;
import com.concentrix.hiringdata.service.IAuthenticationService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/web")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class WebController {

    IAuthenticationService IAuthenticationService;

    @GetMapping({"/", "/login"})
    public String loginPage(Model model, @RequestParam(required = false) String error) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication != null && authentication.isAuthenticated() && 
            !"anonymousUser".equals(authentication.getPrincipal())) {
            return "redirect:/web/dashboard";
        }
        
        model.addAttribute("pageTitle", "Đăng nhập - Hiring Data Management");
        model.addAttribute("loginRequest", new LoginRequest());
        if (error != null) {
            model.addAttribute("errorMessage", "Email hoặc mật khẩu không đúng!");
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(LoginRequest loginRequest, HttpServletResponse response, Model model) {
        try {
            var loginResponse = IAuthenticationService.login(loginRequest, response);
            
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
                response.addCookie(cookie);
            }
            return "redirect:/web/dashboard";
        } catch (Exception e) {
            log.error("Login failed for user: {}", loginRequest.getEmail(), e);
            model.addAttribute("errorMessage", "Email hoặc mật khẩu không đúng!");
            model.addAttribute("loginRequest", loginRequest);
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || 
            "anonymousUser".equals(authentication.getPrincipal())) {
            return "redirect:/web/login";
        }
        model.addAttribute("isAuthenticated", true);
        model.addAttribute("username", authentication.getName());
        Set<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toSet());
        if (roles.contains("ROLE_ADMIN") || roles.contains("ROLE_HR")) {
            return "redirect:/web/dashboard/hr";
        }
        if (roles.contains("ROLE_PS")) {
            return "redirect:/web/dashboard/ps";
        }
        model.addAttribute("pageTitle", "Dashboard - Hiring Data Management");
        return "dashboard";
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @GetMapping("/dashboard/hr")
    public String dashboardHr(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("pageTitle", "Dashboard HR - Hiring Data Management");
        model.addAttribute("isAuthenticated", true);
        model.addAttribute("username", authentication != null ? authentication.getName() : "");
        return "dashboard-hr";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PS')")
    @GetMapping("/dashboard/ps")
    public String dashboardPs(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("pageTitle", "Dashboard PS - Hiring Data Management");
        model.addAttribute("isAuthenticated", true);
        model.addAttribute("username", authentication != null ? authentication.getName() : "");
        return "dashboard-ps";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        try {
            IAuthenticationService.logout(request, response);
        } catch (Exception e) {
            log.error("Logout failed", e);
        }
        return "redirect:/web/login";
    }
}
