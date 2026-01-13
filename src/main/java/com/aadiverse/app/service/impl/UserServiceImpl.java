package com.aadiverse.app.service.impl;

import com.aadiverse.app.dto.UserLoginRequest;
import com.aadiverse.app.dto.UserRegisterRequest;
import com.aadiverse.app.entity.Role;
import com.aadiverse.app.entity.User;
import com.aadiverse.app.exception.InvalidCredentialsException;
import com.aadiverse.app.exception.ResourceAlreadyExistsException;
import com.aadiverse.app.repository.UserRepository;
import com.aadiverse.app.security.JwtUtil;
import com.aadiverse.app.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    //Constructor to set the user repository and password encoder
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }


    @Override
    public void registerUser(UserRegisterRequest request) {
        //check if email is already exists or not
        if (userRepository.existsByEmail((request.getEmail()))) {
            throw new ResourceAlreadyExistsException("Email already exists");
        }

        // now create user object and set its values and store in database
        User user = new User();
        user.setName(request.getName());
        user.setActive(true);
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ADMIN);

        // now save in database
        userRepository.save(user);
    }

    @Override
    public String loginUser(UserLoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Email or password are invalid")
                );

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Email or password are invalid");
        }

        // 🪪 Generate JWT
        return jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );
    }

}
