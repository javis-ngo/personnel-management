package com.concentrix.hiringdata.service.impl;

import com.concentrix.hiringdata.dto.request.ChangePasswordRequest;
import com.concentrix.hiringdata.dto.request.LoginRequest;
import com.concentrix.hiringdata.dto.response.LoginResponse;
import com.concentrix.hiringdata.dto.response.RefreshResponse;
import com.concentrix.hiringdata.exception.CustomException;
import com.concentrix.hiringdata.exception.ErrorCode;
import com.concentrix.hiringdata.entity.Account;
import com.concentrix.hiringdata.repository.AccountRepository;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceImplTest {

    @Mock
    AccountRepository accountRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @Mock
    HttpServletRequest httpServletRequest;

    @Mock
    HttpServletResponse httpServletResponse;

    @InjectMocks
    AuthenticationServiceImpl authenticationService;

    private static final String SIGNER_KEY = "0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef"; // 64 chars for HS512

    @BeforeEach
    void setup() {
        ReflectionTestUtils.setField(authenticationService, "SIGNER_KEY", SIGNER_KEY);
        ReflectionTestUtils.setField(authenticationService, "VALID_DURATION", 60L);
        ReflectionTestUtils.setField(authenticationService, "REFRESHABLE_DURATION", 120L);
        ReflectionTestUtils.setField(authenticationService, "ISSUER", "test-issuer");
    }

    @Test
    @DisplayName("login() success sets cookie and returns bearer access token")
    void login_success() {
        Account account = Account.builder()
                .accountId(1L)
                .email("user@example.com")
                .password("encoded")
                .build();
        when(accountRepository.findByEmail("user@example.com")).thenReturn(Optional.of(account));
        when(passwordEncoder.matches("raw", "encoded")).thenReturn(true);

        LoginRequest req = new LoginRequest();
        req.setEmail("user@example.com");
        req.setPassword("raw");

        LoginResponse resp = authenticationService.login(req, httpServletResponse);

        assertThat(resp.getToken()).startsWith("Bearer ");
        ArgumentCaptor<Cookie> cookieCaptor = ArgumentCaptor.forClass(Cookie.class);
        verify(httpServletResponse, atLeastOnce()).addCookie(cookieCaptor.capture());
        assertThat(cookieCaptor.getAllValues()).anyMatch(c -> c.getName().equals("refresh_token") && c.isHttpOnly());
    }

    @Test
    @DisplayName("login() throws when password incorrect")
    void login_passwordIncorrect() {
        Account account = Account.builder().accountId(1L).email("user@example.com").password("encoded").build();
        when(accountRepository.findByEmail("user@example.com")).thenReturn(Optional.of(account));
        when(passwordEncoder.matches("raw", "encoded")).thenReturn(false);

        LoginRequest req = new LoginRequest();
        req.setEmail("user@example.com");
        req.setPassword("raw");

        assertThatThrownBy(() -> authenticationService.login(req, httpServletResponse))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining(ErrorCode.PASSWORD_INCORRECT.getMessageTemplate());
    }

    @Test
    @DisplayName("login() throws when email not found")
    void login_emailNotFound() {
        when(accountRepository.findByEmail("missing@example.com")).thenReturn(Optional.empty());
        LoginRequest req = new LoginRequest();
        req.setEmail("missing@example.com");
        req.setPassword("raw");

        assertThatThrownBy(() -> authenticationService.login(req, httpServletResponse))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining(ErrorCode.EMAIL_NOT_FOUND.getMessageTemplate());
    }

    @Test
    @DisplayName("logout() with no cookie clears client cookie and returns")
    void logout_noCookie() throws ParseException, JOSEException {
        when(httpServletRequest.getCookies()).thenReturn(null);

        authenticationService.logout(httpServletRequest, httpServletResponse);

        verify(httpServletResponse, atLeastOnce()).addCookie(argThat(c -> c.getName().equals("refresh_token") && c.getMaxAge() == 0));
    }

    @Test
    @DisplayName("logout() with invalid token leads to parse/verify error but clears cookie")
    void logout_invalidToken() {
        when(httpServletRequest.getCookies()).thenReturn(new Cookie[]{new Cookie("refresh_token", "not-a-jwt")});

        assertThatThrownBy(() -> authenticationService.logout(httpServletRequest, httpServletResponse))
                .isInstanceOf(CustomException.class);
        verify(httpServletResponse, atLeastOnce()).addCookie(argThat(c -> c.getName().equals("refresh_token") && c.getMaxAge() == 0));
    }

    @Test
    @DisplayName("refreshToken() success returns new access token and sets cookie")
    void refreshToken_success() throws Exception {
        String refresh = generateRefreshToken(String.valueOf(1L));
        when(httpServletRequest.getCookies()).thenReturn(new Cookie[]{new Cookie("refresh_token", refresh)});

        Account account = Account.builder().accountId(1L).password("encoded").build();
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        RefreshResponse response = authenticationService.refreshToken(httpServletRequest, httpServletResponse);

        assertThat(response.getAccessToken()).startsWith("Bearer ");
        verify(httpServletResponse, atLeastOnce()).addCookie(argThat(c -> c.getName().equals("refresh_token") && c.isHttpOnly()));
    }

    @Test
    @DisplayName("refreshToken() throws when cookie missing")
    void refreshToken_cookieMissing() {
        when(httpServletRequest.getCookies()).thenReturn(null);

        assertThatThrownBy(() -> authenticationService.refreshToken(httpServletRequest, httpServletResponse))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining(ErrorCode.COOKIE_NOT_FOUND.formatMessage("refresh_token"));
    }

    @Test
    @DisplayName("refreshToken() throws when token expired")
    void refreshToken_expired() throws Exception {
        String expired = generateExpiredToken(String.valueOf(1L));
        when(httpServletRequest.getCookies()).thenReturn(new Cookie[]{new Cookie("refresh_token", expired)});

        assertThatThrownBy(() -> authenticationService.refreshToken(httpServletRequest, httpServletResponse))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining(ErrorCode.TOKEN_EXPIRED.getMessageTemplate());
    }

    @Test
    @DisplayName("changePassword() success saves encoded password")
    void changePassword_success() {
        setAuthentication(String.valueOf(1L));
        Account account = Account.builder().accountId(1L).password("old-encoded").build();
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(passwordEncoder.matches("old-raw", "old-encoded")).thenReturn(true);
        when(passwordEncoder.encode("new-raw")).thenReturn("new-encoded");

        ChangePasswordRequest req = new ChangePasswordRequest();
        req.setCurrentPassword("old-raw");
        req.setNewPassword("new-raw");
        req.setConfirmPassword("new-raw");

        authenticationService.changePassword(req);

        verify(accountRepository).save(argThat(a -> "new-encoded".equals(a.getPassword())));
    }

    @Test
    @DisplayName("changePassword() throws when confirm mismatch")
    void changePassword_confirmMismatch() {
        setAuthentication(String.valueOf(1L));
        Account account = Account.builder().accountId(1L).password("old-encoded").build();
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        ChangePasswordRequest req = new ChangePasswordRequest();
        req.setCurrentPassword("old-raw");
        req.setNewPassword("new-raw");
        req.setConfirmPassword("different");

        assertThatThrownBy(() -> authenticationService.changePassword(req))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining(ErrorCode.CONFIRM_PASSWORD_NOT_MATCH.getMessageTemplate());
    }

    @Test
    @DisplayName("changePassword() throws when current password incorrect")
    void changePassword_currentIncorrect() {
        setAuthentication(String.valueOf(1L));
        Account account = Account.builder().accountId(1L).password("old-encoded").build();
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(passwordEncoder.matches("old-raw", "old-encoded")).thenReturn(false);

        ChangePasswordRequest req = new ChangePasswordRequest();
        req.setCurrentPassword("old-raw");
        req.setNewPassword("new-raw");
        req.setConfirmPassword("new-raw");

        assertThatThrownBy(() -> authenticationService.changePassword(req))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining(ErrorCode.CURRENT_PASSWORD_INCORRECT.getMessageTemplate());
    }

    private void setAuthentication(String eid) {
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(new TestingAuthenticationToken(eid, null));
        SecurityContextHolder.setContext(context);
    }

    private String generateRefreshToken(String eid) throws Exception {
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);
        Date expiryTime = Date.from(Instant.now().plus(120, ChronoUnit.SECONDS));
        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(eid)
                .issuer("test-issuer")
                .issueTime(new Date())
                .expirationTime(expiryTime)
                .jwtID("test-jti")
                .claim("role", "ROLE_ADMIN")
                .build();
        JWSObject jwsObject = new JWSObject(header, new Payload(claimsSet.toJSONObject()));
        jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
        return jwsObject.serialize();
    }

    private String generateExpiredToken(String eid) throws Exception {
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);
        Date expiryTime = Date.from(Instant.now().minus(60, ChronoUnit.SECONDS));
        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(eid)
                .issuer("test-issuer")
                .issueTime(new Date())
                .expirationTime(expiryTime)
                .jwtID("expired-jti")
                .claim("role", "ROLE_ADMIN")
                .build();
        JWSObject jwsObject = new JWSObject(header, new Payload(claimsSet.toJSONObject()));
        jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
        return jwsObject.serialize();
    }
}


