package com.tienda.tienda_backend.dto;

import com.tienda.tienda_backend.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {

    private String token;

    private Long id;

    private String name;

    private String username;

    private String email;

    private Role role;

    private Boolean active;
}