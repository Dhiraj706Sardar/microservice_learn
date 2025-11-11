package com.user.service.userservice.services;

import java.util.List;

import com.user.service.userservice.entity.User;

public interface UserService {
    List<User> getAllUsers();

    User getUserById(String userId);

    User saveUser(User user);

    Void deleteUser(String userId);

    User updateUser(User user, String userId);

    User getUserByEmail(String email);

}
