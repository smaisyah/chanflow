package com.chanflow.model.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private Long id;

    private String username;

    private String fullName;

    private String email;

    private String role;

    private String token;

    private String tokenType;
}
