package com.tienda.tienda_backend.dto;

import com.tienda.tienda_backend.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class UserResponse {

    private Long id;

    private String name;

    private String username;

    private String email;

    private Role role;

    private Boolean active;

    private LocalDateTime createdAt;
}