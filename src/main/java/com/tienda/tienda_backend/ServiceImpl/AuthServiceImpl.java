package com.tienda.tienda_backend.ServiceImpl;

import com.tienda.tienda_backend.dto.AuthRequest;
import com.tienda.tienda_backend.dto.AuthResponse;
import com.tienda.tienda_backend.model.User;
import com.tienda.tienda_backend.repository.UserRepository;
import com.tienda.tienda_backend.security.JwtService;
import com.tienda.tienda_backend.service.AuthService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(
            UserRepository userRepository,
            JwtService jwtService,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthResponse login(AuthRequest authRequest) {

        if (authRequest.getUsername() == null || authRequest.getUsername().isBlank()) {
            throw new RuntimeException("El username es obligatorio");
        }

        if (authRequest.getPassword() == null || authRequest.getPassword().isBlank()) {
            throw new RuntimeException("La contraseña es obligatoria");
        }

        User user = userRepository
                .findByUsername(authRequest.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("Usuario o contraseña incorrectos")
                );

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new RuntimeException("El usuario está inactivo");
        }

        if (!passwordEncoder.matches(
                authRequest.getPassword(),
                user.getPassword()
        )) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                token,
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getActive()
        );
    }
}