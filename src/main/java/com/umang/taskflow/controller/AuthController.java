package com.umang.taskflow.controller;

import com.umang.taskflow.model.User;
import com.umang.taskflow.service.AuthService;

public class AuthController {

    private final AuthService service = new AuthService();

    public boolean register(User user) {
        return service.register(user);
    }

    public User login(String email, String password) {
        return service.login(email, password);
    }

}