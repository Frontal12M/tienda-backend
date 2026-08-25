package com.tienda.tienda_backend.dto;


import com.tienda.tienda_backend.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String name;

    private String username;

    private String email;

    private String password;

    private Role role;
}