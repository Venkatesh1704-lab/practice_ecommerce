package com.ecommerce.aritha.service;

import com.ecommerce.aritha.dto.OrderResponse;
import com.ecommerce.aritha.dto.UserResponse;
import com.ecommerce.aritha.entity.Orders;
import com.ecommerce.aritha.entity.Product;
import org.springframework.security.core.Authentication;
import com.ecommerce.aritha.entity.User;
import com.ecommerce.aritha.repository.OrderRepository;
import com.ecommerce.aritha.repository.ProductRepository;
import com.ecommerce.aritha.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    public Orders createOrder(String username, Long productId, int quantity) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Orders order = new Orders();
        order.setUsers(user);
        order.setProduct(product);
        order.setQuantity(quantity);

        return orderRepository.save(order);
    }

    public List<OrderResponse> getOrdersByUsername(String username) {
        // Fetch orders from database by username
        List<Orders> orders = orderRepository.findByUsersUsername(username);

        // Convert Order entities to OrderResponse DTOs
        return orders.stream()
                .map(order -> {
                    User user = order.getUsers();

                    UserResponse userResponse = new UserResponse(
                    );
                    userResponse.setId(user.getId());
                    userResponse.setUsername(user.getUsername());

                    return new OrderResponse(
                            order.getId(),
                            order.getQuantity(),
                            userResponse
                    );
                })
                .toList();
    }
}
