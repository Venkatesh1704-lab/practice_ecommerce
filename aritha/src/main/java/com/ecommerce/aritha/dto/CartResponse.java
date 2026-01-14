package com.ecommerce.aritha.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CartResponse {
    private Long id;
    private UserResponse user;
    private List<CartItemResponse> items;
    private double totalAmount;

}
