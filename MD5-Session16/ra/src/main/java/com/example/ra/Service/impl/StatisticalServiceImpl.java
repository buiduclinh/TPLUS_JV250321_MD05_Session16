package com.example.ra.Service.impl;

import com.example.ra.Model.entity.OrderService;
import com.example.ra.Model.entity.OrderStatus;
import com.example.ra.Repository.OrderServiceRepository;
import com.example.ra.Service.StatisticalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class StatisticalServiceImpl implements StatisticalService {

    @Autowired
    private OrderServiceRepository repository;

    public long getTotalCustomers() {
        return repository.findAll().stream().map(OrderService::getPhoneNumber).distinct().count();
    }

    public long getTotalOrders() {
        return repository.count();
    }

    public long getTotalCompletedOrders() {
        return repository.findAll().stream().filter(o -> o.getStatus() == OrderStatus.SUCCESS).count();
    }

    public double getTotalRevenueThisMonth() {
        LocalDate now = LocalDate.now();
        return repository.findAll().stream()
                .filter(o -> o.getStatus() == OrderStatus.SUCCESS
                        && o.getTime().getMonth() == now.getMonth()
                        && o.getTime().getYear() == now.getYear())
                .mapToDouble(OrderService::getTotalPrice)
                .sum();
    }
}
