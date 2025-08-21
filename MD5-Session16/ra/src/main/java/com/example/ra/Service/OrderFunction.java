package com.example.ra.Service;

import com.example.ra.Model.entity.OrderService;

public interface OrderFunction {
    OrderService editOrder(Long id, OrderService newOrder);
    boolean cancelOrder(Long id);
}
