package com.ecommerce.aritha.controller;

import com.ecommerce.aritha.dto.AddToCartRequest;
import com.ecommerce.aritha.dto.CartResponse;
import com.ecommerce.aritha.entity.Cart;
import com.ecommerce.aritha.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<Cart> addToCart(
            @RequestBody AddToCartRequest request,
            Authentication authentication
    ) {
        String username = authentication.getName();
        Cart cart = cartService.addToCart(
                username,
                request.getProductId(),
                request.getQuantity()
        );
        return ResponseEntity.ok(cart);
    }

    @GetMapping
    public ResponseEntity<CartResponse> viewCart(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(cartService.getCartResponse(username));
    }


}
