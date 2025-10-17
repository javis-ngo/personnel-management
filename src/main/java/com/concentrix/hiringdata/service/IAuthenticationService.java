package com.concentrix.hiringdata.service;

import com.concentrix.hiringdata.dto.request.ChangePasswordRequest;
import com.concentrix.hiringdata.dto.request.LoginRequest;
import com.concentrix.hiringdata.dto.response.LoginResponse;
import com.concentrix.hiringdata.dto.response.RefreshResponse;
import com.nimbusds.jose.JOSEException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.text.ParseException;

public interface IAuthenticationService {

    LoginResponse login(LoginRequest request, HttpServletResponse httpServletResponse);

    void logout(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
            throws ParseException, JOSEException;

    RefreshResponse refreshToken(HttpServletRequest request, HttpServletResponse response)
            throws ParseException, JOSEException ;

    void changePassword(ChangePasswordRequest request);

}

