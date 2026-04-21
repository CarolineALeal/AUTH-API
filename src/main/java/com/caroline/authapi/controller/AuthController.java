package com.caroline.authapi.controller;
import com.caroline.authapi.dto.LoginResponse;
import com.caroline.authapi.domain.entity.User;
import com.caroline.authapi.dto.*;
import com.caroline.authapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@RequestBody @Valid RegisterRequest request) {
        return new ApiResponse<>(
                true,
                authService.register(request),
                "Usuário criado com sucesso"
        );
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request) {
        return new ApiResponse<>(
                true,
                authService.login(request),
                "Login realizado com sucesso"
        );
    }
}