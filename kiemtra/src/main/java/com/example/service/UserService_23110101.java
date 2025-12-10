package com.example.service;

import com.example.dao.UserDao_23110101;
import com.example.model.User_23110101;

public class UserService_23110101 {
    private UserDao_23110101 dao = new UserDao_23110101();

    public User_23110101 login(String username, String password) {
        return dao.findByUsernameAndPassword(username, password);
    }

    public void register(User_23110101 user) {
        dao.create(user);
    }
}