package com.ecommerce.aritha.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Data

public class AddToCartRequest {
    private Long productId;
    private int quantity;
}
