package com.victordev.course_ielts.dto.request;

import com.victordev.course_ielts.common.enums.Role;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private Role role;
}

