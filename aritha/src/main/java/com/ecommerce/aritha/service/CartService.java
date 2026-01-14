package com.ecommerce.aritha.service;

import com.ecommerce.aritha.dto.CartResponse;
import com.ecommerce.aritha.dto.CartItemResponse;
import com.ecommerce.aritha.dto.UserResponse;
import com.ecommerce.aritha.entity.Cart;
import com.ecommerce.aritha.entity.CartItem;
import com.ecommerce.aritha.entity.Product;
import com.ecommerce.aritha.entity.User;
import com.ecommerce.aritha.repository.CartRepository;
import com.ecommerce.aritha.repository.ProductRepository;
import com.ecommerce.aritha.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Cart addToCart(String username, Long productId, int quantity) {

        User user = userRepository.findByUsername(String.valueOf(username))
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUserUsername(username)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(
                    existingItem.get().getQuantity() + quantity
            );
        } else {
            CartItem item = new CartItem();
            item.setCart(cart);
            item.setProduct(product);
            item.setQuantity(quantity);
            cart.getItems().add(item);
        }

        return cartRepository.save(cart);
    }

    public Cart getCart(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return cartRepository.findByUserUsername(username)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setUser(user);
                    return cartRepository.save(cart);
                });
    }
        public CartResponse toCartResponse(Cart cart) {

        // 1️⃣ Create UserResponse FIRST
        UserResponse user = new UserResponse(
                cart.getUser().getId(),
                cart.getUser().getUsername()
        );

        // 2️⃣ Convert CartItems → CartItemResponse
        List<CartItemResponse> items = cart.getItems().stream()
                .map(item -> new CartItemResponse(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getProduct().getPrice()
                ))
                .toList();

        // 3️⃣ Calculate total
        double total = items.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        // 4️⃣ Build CartResponse
        CartResponse response = new CartResponse();
        response.setId(cart.getId());
        response.setUser(user);          // ✅ now user exists
        response.setItems(items);
        response.setTotalAmount(total);

        return response;
    }
    public CartResponse getCartResponse(String username) {
        Cart cart = getCart(username);
        return toCartResponse(cart);
    }
}

