package com.amazon.auth.controller;

import com.amazon.auth.dto.LoginRequest;
import com.amazon.auth.dto.LoginResponse;
import com.amazon.auth.dto.RegisterRequest;
import com.amazon.auth.entity.User;
import com.amazon.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping
    public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest){

        authService.register(registerRequest);
        return ResponseEntity.ok("user registered");
    }

    @PostMapping("login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse=authService.login(loginRequest);
        return ResponseEntity.ok(loginResponse.toString());
    }
}
