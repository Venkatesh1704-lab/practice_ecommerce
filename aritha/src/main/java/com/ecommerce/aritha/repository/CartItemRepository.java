package com.ecommerce.aritha.repository;

import com.ecommerce.aritha.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
