package com.example.ra.Controller;

import com.example.ra.Service.StatisticalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticalController {

    @Autowired
    private StatisticalService service;

    @GetMapping("/statisticals")
    public String getStatisticals(Model model) {
        model.addAttribute("totalCustomers", service.getTotalCustomers());
        model.addAttribute("totalOrders", service.getTotalOrders());
        model.addAttribute("totalCompletedOrders", service.getTotalCompletedOrders());
        model.addAttribute("totalRevenue", service.getTotalRevenueThisMonth());
        return "statistical";
    }
}