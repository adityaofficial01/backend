package com.aadiverse.app.service;

import com.aadiverse.app.dto.UserLoginRequest;
import com.aadiverse.app.dto.UserRegisterRequest;

public interface UserService {
    // Method to handle user registration
    void registerUser(UserRegisterRequest request);

    // Method to handle user login
    String loginUser(UserLoginRequest request);
}

