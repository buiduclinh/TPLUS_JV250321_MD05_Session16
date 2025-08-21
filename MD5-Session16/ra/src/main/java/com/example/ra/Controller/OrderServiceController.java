package com.example.ra.Controller;

import com.example.ra.Model.entity.OrderService;
import com.example.ra.Model.entity.OrderStatus;
import com.example.ra.Repository.OrderServiceRepository;
import com.example.ra.Service.OrderFunction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orderService")
public class OrderServiceController {
    @Autowired
    private OrderServiceRepository repository;

    @Autowired
    private OrderFunction orderFunction;

    @GetMapping("/service/{id}/add")
    public String showAddForm(@PathVariable Long id, Model model) {
        OrderService order = new OrderService();
        order.setStatus(OrderStatus.PENDING);
        model.addAttribute("order", order);
        model.addAttribute("serviceId", id);
        return "orderService";
    }

    @PostMapping("/service/{id}/add")
    public String addOrder(@PathVariable Long id,
                           @ModelAttribute("order") OrderService order) {
        order.setStatus(OrderStatus.PENDING);
        repository.save(order);
        return "redirect:/orders";
    }

    @GetMapping
    public String listOrders(Model model,
                             @RequestParam(defaultValue = "0") int page) {
        Page<OrderService> orders = repository.findAll(PageRequest.of(page, 5));
        model.addAttribute("orders", orders);
        return "orders";
    }

    @GetMapping("/changeStatus/{id}")
    public String changeStatus(@PathVariable Long id, Model model) {
        OrderService order = repository.findById(id).orElse(null);
        if (order != null) {
            if (order.getStatus() == OrderStatus.PENDING) {
                order.setStatus(OrderStatus.CONFIRM);
            } else if (order.getStatus() == OrderStatus.CONFIRM) {
                order.setStatus(OrderStatus.SUCCESS);
            } else {
                model.addAttribute("error", "Không thể cập nhật trạng thái này!");
                return "error";
            }
            repository.save(order);
        }
        return "redirect:/orders";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        OrderService order = repository.findById(id).orElse(null);
        model.addAttribute("order", order);
        return "orderEdit";
    }

    @PostMapping("/edit/{id}")
    public String editOrder(@PathVariable Long id,
                            @ModelAttribute("order") OrderService order) {
        orderFunction.editOrder(id, order);
        return "redirect:/orders";
    }

    @GetMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Long id) {
        orderFunction.cancelOrder(id);
        return "redirect:/orders";
    }
}
