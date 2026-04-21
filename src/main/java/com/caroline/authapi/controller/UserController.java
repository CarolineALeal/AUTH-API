package com.caroline.authapi.controller;

import com.caroline.authapi.dto.ApiResponse;
import com.caroline.authapi.dto.UserResponse;
import com.caroline.authapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ApiResponse<UserResponse> me(Authentication authentication) {

        String email = authentication.getName();

        UserResponse user = userService.getByEmail(email);

        return new ApiResponse<>(
                true,
                user,
                "Usuário autenticado com sucesso"
        );
    }
}