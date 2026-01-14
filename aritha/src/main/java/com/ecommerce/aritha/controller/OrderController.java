package com.ecommerce.aritha.controller;


import com.ecommerce.aritha.dto.OrderResponse;
import com.ecommerce.aritha.entity.Orders;
import com.ecommerce.aritha.dto.OrderRequest;
import com.ecommerce.aritha.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * PLACE ORDER (USER)
     * JWT REQUIRED
     */
    @PostMapping
    public ResponseEntity<Orders> placeOrder(
            @RequestBody OrderRequest request,
            Authentication authentication) {

        String username = authentication.getName(); // FROM JWT

        Orders order = orderService.createOrder(
                username,
                request.getProductId(),
                request.getQuantity()
        );
        System.out.println("AUTH USER = " + authentication.getName());
        return ResponseEntity.ok(order);
    }
    // ✅ GET ORDERS OF LOGGED-IN USER
    @GetMapping
    public List<OrderResponse> getMyOrders(Authentication authentication) {
        System.out.println("AUTH USER = " + authentication.getName());

        return orderService.getOrdersByUsername(authentication.getName());
    }
}

