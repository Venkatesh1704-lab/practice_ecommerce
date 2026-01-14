package com.ecommerce.aritha.controller;

import com.ecommerce.aritha.dto.ProductResponse;
import com.ecommerce.aritha.entity.Product;
import com.ecommerce.aritha.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET all products
    @GetMapping
    public List<ProductResponse> getProducts() {
        return productService.getAllProducts();
    }

    // ADD a product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }
}
