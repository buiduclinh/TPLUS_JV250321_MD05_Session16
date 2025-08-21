package com.example.ra.Service.impl;


import com.example.ra.Model.entity.OrderService;
import com.example.ra.Model.entity.OrderStatus;
import com.example.ra.Repository.OrderServiceRepository;
import com.example.ra.Service.OrderFunction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderFunctionImpl implements OrderFunction {
    @Autowired
    private OrderServiceRepository  orderServiceRepository;

    @Override
    public OrderService editOrder(Long id, OrderService newOrder) {
        Optional<OrderService> optional = orderServiceRepository.findById(id);
        if (optional.isPresent()) {
            OrderService order = optional.get();
            order.setTime(newOrder.getTime());
            order.setPetName(newOrder.getPetName());
            order.setPhoneNumber(newOrder.getPhoneNumber());
            order.setCustomerName(newOrder.getCustomerName());
            order.setTotalPrice(newOrder.getTotalPrice());
            return orderServiceRepository.save(order);
        }
        return null;
    }

    @Override
    public boolean cancelOrder(Long id) {
        Optional<OrderService> optional = orderServiceRepository.findById(id);
        if (optional.isPresent()) {
            OrderService order = optional.get();
            if (order.getStatus() != OrderStatus.SUCCESS) {
                order.setStatus(OrderStatus.CANCEL);
                orderServiceRepository.save(order);
                return true;
            }
        }
        return false;
    }
}
