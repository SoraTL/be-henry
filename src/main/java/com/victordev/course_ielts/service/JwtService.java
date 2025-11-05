package com.victordev.course_ielts.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

public interface JwtService {

    public String generateAccessToken(Authentication auth);

    public String generateRefreshToken(String username);

    public Jwt parseAndValidate(String token);

}
