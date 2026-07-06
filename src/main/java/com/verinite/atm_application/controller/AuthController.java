package com.verinite.atm_application.controller;

import com.verinite.atm_application.dto.LoginRequest;
import com.verinite.atm_application.dto.LoginResponse;
import com.verinite.atm_application.dto.RegisterRequest;
import com.verinite.atm_application.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        System.out.println("Login API Called");
        return ResponseEntity.ok(authService.login(request));

    }
}