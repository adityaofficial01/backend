package com.aadiverse.app.admin.dashboard.service.impl;

import com.aadiverse.app.admin.dashboard.dto.DashboardStatsResponse;
import com.aadiverse.app.admin.dashboard.service.AdminDashboardService;
import com.aadiverse.app.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;

    public AdminDashboardServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public DashboardStatsResponse getDashboardStats() {
        long totalusers = userRepository.count();
        long totalActiveUsers = userRepository.countByActiveTrue();
        long totalInactiveUsers = userRepository.countByActiveFalse();

        return new DashboardStatsResponse(
                totalusers,
                totalActiveUsers,
                totalInactiveUsers
        );
    }
}
