package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.AuthRequest;
import com.tienda.tienda_backend.dto.AuthResponse;
import com.tienda.tienda_backend.service.AuthService;
import com.tienda.tienda_backend.util.JSONResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<JSONResponse> login(@RequestBody AuthRequest authRequest) {

        AuthResponse authResponse = authService.login(authRequest);

        JSONResponse response = new JSONResponse(
                "Login correcto",
                authResponse,
                true
        );

        return ResponseEntity.ok(response);
    }
}