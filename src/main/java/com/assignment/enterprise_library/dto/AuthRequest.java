package com.assignment.enterprise_library.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
