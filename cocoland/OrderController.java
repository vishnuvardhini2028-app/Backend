package com.example.cocoland.controller;

import com.example.cocoland.entity.Order;
import com.example.cocoland.entity.Order.OrderStatus;
import com.example.cocoland.entity.Order.PaymentStatus;
import com.example.cocoland.reop.OrderRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo) {
        this.repo = repo;
    }

    // SAVE ORDERS
    @PostMapping
    public List<Order> saveOrders(@RequestBody List<Order> orders) {

        for (Order order : orders) {
            order.setStatus(OrderStatus.PENDING);
            order.setPaymentStatus(PaymentStatus.PENDING);

            order.setTotalAmount(order.getPricePerItem() * order.getQuantity());
        }

        return repo.saveAll(orders);
    }

    // GET ALL
    @GetMapping
    public List<Order> getAllOrders() {
        return repo.findAll();
    }

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id,
                               @RequestParam String status) {

        Order order = repo.findById(id).orElseThrow();

        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));

        return repo.save(order);
    }

    // MARK PAID
    @PutMapping("/{id}/payment")
    public Order updatePayment(@PathVariable Long id) {

        Order order = repo.findById(id).orElseThrow();
        order.setPaymentStatus(PaymentStatus.PAID);

        return repo.save(order);
    }
}