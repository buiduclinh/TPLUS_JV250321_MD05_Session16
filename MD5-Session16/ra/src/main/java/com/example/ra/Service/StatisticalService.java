package com.example.ra.Service;

public interface StatisticalService {
    long getTotalCustomers();
    long getTotalOrders();
    long getTotalCompletedOrders();
    double getTotalRevenueThisMonth();

}
