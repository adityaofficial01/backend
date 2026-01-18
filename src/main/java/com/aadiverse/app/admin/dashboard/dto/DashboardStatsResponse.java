package com.aadiverse.app.admin.dashboard.dto;

public class DashboardStatsResponse {
    private long totalUsers;
    private long activeUsers;
    private long inactiveUsers;

    public DashboardStatsResponse(long totalUsers, long activeUsers, long inactiveUsers) {
        this.totalUsers = totalUsers;
        this.activeUsers = activeUsers;
        this.inactiveUsers = inactiveUsers;
    }

    public long getTotalUsers(){
        return totalUsers;
    }
    public long getActiveUsers(){
        return activeUsers;
    }
    public long getInactiveUsers(){
        return inactiveUsers;
    }
}
