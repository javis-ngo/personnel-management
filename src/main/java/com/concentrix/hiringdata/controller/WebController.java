package com.concentrix.hiringdata.controller;

import com.concentrix.hiringdata.dto.request.LoginRequest;
import com.concentrix.hiringdata.dto.response.LoginResponse;
import com.concentrix.hiringdata.service.AuthenticationService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/web")
@RequiredArgsConstructor
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class WebController {
    
    AuthenticationService authenticationService;
    
    @GetMapping("/login")
    public String loginPage(Model model) {
        if (isAuthenticated()) {
            return "redirect:/web/dashboard";
        }
        model.addAttribute("loginRequest", new LoginRequest());
        return "login";
    }
    
    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest,
                       BindingResult bindingResult,
                       HttpServletResponse response,
                       RedirectAttributes redirectAttributes) {
        
        if (bindingResult.hasErrors()) {
            return "login";
        }
        
        try {
            LoginResponse loginResponse = authenticationService.login(loginRequest, response);
            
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
                response.addCookie(cookie);
            }
            
            redirectAttributes.addFlashAttribute("successMessage", "Đăng nhập thành công!");
            return "redirect:/web/dashboard";
            
        } catch (Exception e) {
            log.error("Login error: ", e);
            redirectAttributes.addFlashAttribute("errorMessage", "Tên đăng nhập hoặc mật khẩu không đúng!");
            return "redirect:/web/login";
        }
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        if (!isAuthenticated()) {
            return "redirect:/web/login";
        }
        
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        model.addAttribute("username", username);
        model.addAttribute("authorities", authentication.getAuthorities());
        
        return "dashboard";
    }
    
    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response, 
                        RedirectAttributes redirectAttributes) {
        try {
            authenticationService.logout(request, response);
            redirectAttributes.addFlashAttribute("successMessage", "Đăng xuất thành công!");
        } catch (Exception e) {
            log.error("Logout error: ", e);
        }
        return "redirect:/web/login";
    }
    
    @GetMapping("/")
    public String home() {
        if (isAuthenticated()) {
            return "redirect:/web/dashboard";
        }
        return "redirect:/web/login";
    }
    
    private boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && 
               authentication.isAuthenticated() && 
               !"anonymousUser".equals(authentication.getName());
    }
}
