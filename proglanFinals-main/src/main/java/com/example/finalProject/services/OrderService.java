package com.example.finalProject.services;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.finalProject.model.Order;
import com.example.finalProject.model.OrderTotal;

@Service
public interface OrderService {
    List<Order> getAllOrders();

    Optional<Order> getOrderById(Long id);

    Order addOrder(Order order);

    Order updateOrder(Long id, Order order);

    OrderTotal totalOrder();

    Boolean deletedOrder(Long id);
}
