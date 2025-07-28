package com.authservice.controller;

import com.authservice.dto.get.GetAuthResponseDto;
import com.authservice.dto.post.PostLoginDto;
import com.authservice.dto.post.PostRegisterDto;
import com.authservice.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Operation(summary = "Register new user")
    @PostMapping("/register")
    public GetAuthResponseDto register(@Valid @RequestBody PostRegisterDto registerDto) {
        return authService.register(registerDto);
    }

    @Operation(summary = "Login user")
    @PostMapping("/login")
    public GetAuthResponseDto login(@Valid @RequestBody PostLoginDto loginDto) {
        return authService.login(loginDto);
    }
}