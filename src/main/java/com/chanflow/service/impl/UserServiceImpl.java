package com.chanflow.service.impl;

import com.chanflow.common.ApiResponse;
import com.chanflow.common.ResponseCode;
import com.chanflow.common.ResponseMessage;
import com.chanflow.exception.BusinessException;
import com.chanflow.model.dto.request.LoginRequest;
import com.chanflow.model.dto.request.RegisterRequest;
import com.chanflow.model.dto.response.LoginResponse;
import com.chanflow.model.dto.response.RegisterResponse;
import com.chanflow.model.entity.User;
import com.chanflow.model.enums.AccountStatus;
import com.chanflow.model.enums.Role;
import com.chanflow.repository.UserRepository;
import com.chanflow.security.JwtService;
import com.chanflow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    @Override
    public ApiResponse<RegisterResponse> register(RegisterRequest request) {
        // validasi
        if (userRepository.existsByUsername(request.getUsername())){
            throw new BusinessException(
                    ResponseCode.USERNAME_ALREADY_EXISTS,
                    ResponseMessage.USERNAME_ALREADY_EXISTS);
        }
        if (userRepository.existsByEmail(request.getEmail())){
            throw new BusinessException(
                    ResponseCode.EMAIL_ALREADY_EXISTS,
                    ResponseMessage.EMAIL_ALREADY_EXISTS);
        }

        // mapping DTO -> Entity
        User user = User.builder()
                .username(request.getUsername())
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.CUSTOMER)
                .status(AccountStatus.ACTIVE)
                .build();
        // save user
        user = userRepository.save(user);
        // mapping Entity -> Response
        RegisterResponse response = RegisterResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
        // return ApiResponse
        return ApiResponse.<RegisterResponse>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.REGISTER_SUCCESS)
                .data(response)
                .build();
    }

    @Override
    public ApiResponse<LoginResponse> login(LoginRequest request) {
        //Validasi
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessException(
                        ResponseCode.USER_NOT_FOUND,
                        ResponseMessage.USER_NOT_FOUND));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new BusinessException(
                    ResponseCode.INVALID_PASSWORD,
                    ResponseMessage.INVALID_PASSWORD);
        }
        //generate token
        String token = jwtService.generateToken(user);

        //Mapping Response
        LoginResponse response = LoginResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .token(token)
                .tokenType("Bearer")
                .build();
        return ApiResponse.<LoginResponse>builder()
                .error(false)
                .errorNum(ResponseCode.SUCCESS)
                .message(ResponseMessage.LOGIN_SUCCESS)
                .data(response)
                .build();
    }
}
