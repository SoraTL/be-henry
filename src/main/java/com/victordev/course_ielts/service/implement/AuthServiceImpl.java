package com.victordev.course_ielts.service.implement;


import com.victordev.course_ielts.common.enums.Role;
import com.victordev.course_ielts.dto.request.LoginRequest;
import com.victordev.course_ielts.dto.request.RefreshTokenRequest;
import com.victordev.course_ielts.dto.request.RegisterRequest;
import com.victordev.course_ielts.dto.response.TokenResponse;
import com.victordev.course_ielts.model.User;
import com.victordev.course_ielts.repository.UserRepository;
import com.victordev.course_ielts.service.AuthService;
import com.victordev.course_ielts.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public void register(RegisterRequest request) {
        if (userRepo.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        User u = new User();
        u.setUsername(request.getUsername());
        u.setPassword(passwordEncoder.encode(request.getPassword()));
        u.setRole(request.getRole() != null ? request.getRole() : Role.USER);
        userRepo.save(u);
    }

    @Override
    public TokenResponse login(LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        String access = jwtService.generateAccessToken(auth);
        String refresh = jwtService.generateRefreshToken(auth.getName());
        return new TokenResponse(access, refresh);
    }

    @Override
    public TokenResponse refresh(RefreshTokenRequest request) {
        if (!StringUtils.hasText(request.getRefreshToken())) {
            throw new IllegalArgumentException("Missing refresh token");
        }
        Jwt jwt = jwtService.parseAndValidate(request.getRefreshToken());

        Object type = jwt.getClaims().get("type");
        if (type == null || !"refresh".equals(type)) {
            throw new IllegalArgumentException("Invalid refresh token");
        }

        String username = jwt.getSubject();

        Authentication auth = new UsernamePasswordAuthenticationToken(username, null, null);
        String newAccess = jwtService.generateAccessToken(auth);
        String newRefresh = jwtService.generateRefreshToken(username);

        return new TokenResponse(newAccess, newRefresh);
    }
}

