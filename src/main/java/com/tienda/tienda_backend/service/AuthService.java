package com.tienda.tienda_backend.service;

import com.tienda.tienda_backend.dto.AuthRequest;
import com.tienda.tienda_backend.dto.AuthResponse;

public interface AuthService {

    AuthResponse login(AuthRequest authRequest);
}