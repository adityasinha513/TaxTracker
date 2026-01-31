package com.taxtracker.dto.response;

import lombok.Data;

@Data
public class AuthResponse {

    private Long userId;
    private String name;
    private String email;
    private String sessionToken;
}