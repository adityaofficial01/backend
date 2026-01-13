package com.aadiverse.app.service;

import com.aadiverse.app.dto.AdminLoginRequest;

public interface AdminAuthService {
    String login(AdminLoginRequest request);
}
