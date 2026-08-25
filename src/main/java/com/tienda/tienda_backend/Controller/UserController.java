package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.UserResponse;
import com.tienda.tienda_backend.model.User;
import com.tienda.tienda_backend.service.UserService;
import com.tienda.tienda_backend.util.JSONResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    private UserResponse mapToUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getActive(),
                user.getCreatedAt()
        );
    }

    @PostMapping
    public ResponseEntity<JSONResponse> createUser(@Valid @RequestBody User user) {

        User savedUser = userService.createUser(user);

        JSONResponse response = new JSONResponse(
                "Usuario creado correctamente",
                mapToUserResponse(savedUser),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<JSONResponse> getAllUsers() {

        List<UserResponse> users = userService.getAllUsers()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de usuarios",
                users,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    public ResponseEntity<JSONResponse> getActiveUsers() {

        List<UserResponse> users = userService.getActiveUsers()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de usuarios activos",
                users,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JSONResponse> getUserById(@PathVariable Long id) {

        User user = userService.getUserById(id);

        JSONResponse response = new JSONResponse(
                "Usuario encontrado",
                mapToUserResponse(user),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<JSONResponse> getUserByUsername(@PathVariable String username) {

        User user = userService.getUserByUsername(username);

        JSONResponse response = new JSONResponse(
                "Usuario encontrado por username",
                mapToUserResponse(user),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<JSONResponse> getUserByEmail(@PathVariable String email) {

        User user = userService.getUserByEmail(email);

        JSONResponse response = new JSONResponse(
                "Usuario encontrado por correo",
                mapToUserResponse(user),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JSONResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody User user) {

        User updatedUser = userService.updateUser(id, user);

        JSONResponse response = new JSONResponse(
                "Usuario actualizado correctamente",
                mapToUserResponse(updatedUser),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<JSONResponse> activateUser(@PathVariable Long id) {

        User user = userService.activateUser(id);

        JSONResponse response = new JSONResponse(
                "Usuario activado correctamente",
                mapToUserResponse(user),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<JSONResponse> deactivateUser(@PathVariable Long id) {

        User user = userService.deactivateUser(id);

        JSONResponse response = new JSONResponse(
                "Usuario desactivado correctamente",
                mapToUserResponse(user),
                true
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<JSONResponse> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        JSONResponse response = new JSONResponse(
                "Usuario eliminado correctamente",
                null,
                true
        );

        return ResponseEntity.ok(response);
    }
}