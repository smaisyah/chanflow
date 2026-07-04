package com.chanflow.service;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.LoginRequest;
import com.chanflow.model.dto.request.RegisterRequest;
import com.chanflow.model.dto.response.LoginResponse;
import com.chanflow.model.dto.response.RegisterResponse;

public interface UserService {
    ApiResponse<RegisterResponse>register(RegisterRequest request);
    ApiResponse<LoginResponse>login(LoginRequest request);
}
