package com.example.finalProject.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.finalProject.model.Order;
import com.example.finalProject.model.OrderTotal;
import com.example.finalProject.payload.ApiResponse;
import com.example.finalProject.services.impl.OrderServiceImpl;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/kopeetearia-api")
public class OrderController {

    @Autowired
    private OrderServiceImpl orderServiceImpl;

    @PostMapping("/add-order")
    public ResponseEntity<ApiResponse<Order>> addOrder(@RequestBody Order order) {
        Order savedOrder = orderServiceImpl.addOrder(order);

        return ResponseEntity.status(201).body(
            new ApiResponse<>(true, "Order added successfully", savedOrder)
        );
    }

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<Order>>> getAllOrders() {
        return ResponseEntity.ok(
            new ApiResponse<>(true, "Orders retrieved", orderServiceImpl.getAllOrders())
        );
    }

    @GetMapping("/total-bill")
    public ResponseEntity<ApiResponse<OrderTotal>> getTotalBill() {
        OrderTotal total = orderServiceImpl.totalOrder();
        return ResponseEntity.ok(
            new ApiResponse<>(true, "Total fetched successfully", total));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<?>> updateOrder(
            @PathVariable Long id,
            @RequestBody Order order) {

        Optional<Order> existingOrder = orderServiceImpl.getOrderById(id);

        if (existingOrder.isEmpty()) {
            return ResponseEntity.status(404).body(
                new ApiResponse<>(false, "Order not found", null)
            );
        }

        Order updatedOrder = orderServiceImpl.updateOrder(id, order);
        return ResponseEntity.ok(
            new ApiResponse<>(true, "Order updated", updatedOrder)
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<?>> deleteOrder(@PathVariable Long id) {

        boolean deleted = orderServiceImpl.deletedOrder(id);

        if (!deleted) {
            return ResponseEntity.status(404).body(
                new ApiResponse<>(false, "Order not found", null)
            );
        }

        return ResponseEntity.ok(
            new ApiResponse<>(true, "Order deleted", null)
        );
    }
}
