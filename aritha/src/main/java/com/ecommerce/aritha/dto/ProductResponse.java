package com.ecommerce.aritha.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private double price;

}


