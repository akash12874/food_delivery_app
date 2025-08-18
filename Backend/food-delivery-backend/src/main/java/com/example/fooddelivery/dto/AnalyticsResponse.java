package com.example.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class AnalyticsResponse {
    private int totalOrders;
    private double totalRevenue;
    private long activeUsers;

    public AnalyticsResponse(int totalOrders, double totalRevenue, long activeUsers) {
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
        this.activeUsers = activeUsers;
    }

    // Getters and Setters
    public int getTotalOrders() { return totalOrders; }
    public void setTotalOrders(int totalOrders) { this.totalOrders = totalOrders; }

    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }

    public long getActiveUsers() { return activeUsers; }
    public void setActiveUsers(long activeUsers) { this.activeUsers = activeUsers; }
}
//package com.example.fooddelivery.dto;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//
//@Data
//@AllArgsConstructor
//public class AnalyticsResponse {
//    private int orderCount;
//    private double revenue;
//    private long activeUsers;
//}
