package com.aledul.ecommerce_api.controller;

import com.aledul.ecommerce_api.dto.AuthResponseDTO;
import com.aledul.ecommerce_api.dto.LoginRequestDTO;
import com.aledul.ecommerce_api.dto.RegisterRequestDTO;
import com.aledul.ecommerce_api.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO register){
        return ResponseEntity.ok(authService.register(register));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO login){
        return ResponseEntity.ok(authService.login(login));
    }
}
