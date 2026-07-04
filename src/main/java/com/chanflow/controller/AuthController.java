package com.chanflow.controller;

import com.chanflow.common.ApiResponse;
import com.chanflow.model.dto.request.LoginRequest;
import com.chanflow.model.dto.request.RegisterRequest;
import com.chanflow.model.dto.response.LoginResponse;
import com.chanflow.model.dto.response.RegisterResponse;
import com.chanflow.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Tag(name = "Authentication")
@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @Operation(
            summary = "Register User",
            description = "Create new user account")
    @PostMapping("register")
    public ApiResponse<RegisterResponse>register(@Valid @RequestBody RegisterRequest request){
        return userService.register(request);
    }
    @Operation(
            summary = "Login User",
            description = "Login and generate JWT Token")
    @PostMapping
    public ApiResponse<LoginResponse>login(@Valid @RequestBody LoginRequest request){
        return userService.login(request);
    }
}
