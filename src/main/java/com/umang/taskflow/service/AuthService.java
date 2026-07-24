package com.umang.taskflow.service;


import com.umang.taskflow.model.User;
import com.umang.taskflow.repository.UserRepository;

public class AuthService {

    private final UserRepository repository = new UserRepository();

    public boolean register(User user) {
        return repository.registerUser(user);
    }

    public User login(String email, String password) {
        return repository.login(email, password);
    }

}