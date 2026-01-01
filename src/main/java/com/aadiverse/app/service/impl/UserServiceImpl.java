package com.aadiverse.app.service.impl;

import com.aadiverse.app.dto.UserRegisterRequest;
import com.aadiverse.app.entity.Role;
import com.aadiverse.app.entity.User;
import com.aadiverse.app.repository.UserRepository;
import com.aadiverse.app.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //Constructor to set the user repository and password encoder
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public void registerUser(UserRegisterRequest request) {
        System.out.println("requestr" + request);
        //check if email is already exists or not
        if (userRepository.existsByEmail((request.getEmail()))) {
            throw new RuntimeException("Email already exists");
        }

        // now create user object and set its values and store in databse
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.Customer);

        // now save in database
        userRepository.save(user);
    }
}
