package com.victordev.course_ielts.service;


import com.victordev.course_ielts.dto.request.LoginRequest;
import com.victordev.course_ielts.dto.request.RefreshTokenRequest;
import com.victordev.course_ielts.dto.request.RegisterRequest;
import com.victordev.course_ielts.dto.response.TokenResponse;

public interface AuthService {

    void register(RegisterRequest request);

    TokenResponse login(LoginRequest request);

    TokenResponse refresh(RefreshTokenRequest request);

}

