package com.tienda.tienda_backend.service;

import com.tienda.tienda_backend.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    List<User> getAllUsers();

    List<User> getActiveUsers();

    User getUserById(Long id);

    User getUserByUsername(String username);

    User getUserByEmail(String email);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

    User activateUser(Long id);

    User deactivateUser(Long id);
}