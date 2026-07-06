package com.verinite.atm_application.service;

import com.verinite.atm_application.dto.LoginRequest;
import com.verinite.atm_application.dto.RegisterRequest;
import com.verinite.atm_application.dto.LoginResponse;
import com.verinite.atm_application.dto.RegisterRequest;
public interface AuthService {

    String register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}