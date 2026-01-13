package com.aadiverse.app.service.impl;

import com.aadiverse.app.dto.AdminLoginRequest;
import com.aadiverse.app.entity.Role;
import com.aadiverse.app.entity.User;
import com.aadiverse.app.exception.InvalidCredentialsException;
import com.aadiverse.app.repository.UserRepository;
import com.aadiverse.app.security.JwtUtil;
import com.aadiverse.app.service.AdminAuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthServiceImpl implements AdminAuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AdminAuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public String login(AdminLoginRequest request) {

        // TRY to find admin in database using its email
        User admin = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        // check password with databse
        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        //check if role is admin
        if(admin.getRole() != Role.ADMIN){
            throw new InvalidCredentialsException("Invalid email or password or access denied");
        }

        // check if account is active or not
        if(!admin.isActive()){
            throw  new InvalidCredentialsException("Admin has been disabled");
        }

        return jwtUtil.generateToken(admin.getEmail(),admin.getRole().name());


    }
}
