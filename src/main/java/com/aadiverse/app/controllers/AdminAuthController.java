package com.aadiverse.app.controllers;

import com.aadiverse.app.dto.AdminLoginRequest;
import com.aadiverse.app.service.AdminAuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/auth")
public class AdminAuthController {
    private AdminAuthService adminAuthService;

    public AdminAuthController(AdminAuthService adminAuthService) {
        this.adminAuthService = adminAuthService;
    }

    @PostMapping("/login")
    ResponseEntity<?> login(@Valid @RequestBody AdminLoginRequest request){
        String Token = adminAuthService.login(request);
        return ResponseEntity.ok(Token);
    }
}
