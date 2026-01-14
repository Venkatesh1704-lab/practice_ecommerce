package com.ecommerce.aritha.service;

import com.ecommerce.aritha.dto.OrderResponse;
import com.ecommerce.aritha.dto.ProductResponse;
import com.ecommerce.aritha.dto.UserResponse;
import com.ecommerce.aritha.entity.Product;
import com.ecommerce.aritha.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(p -> {
                    ProductResponse response = new ProductResponse();
                    response.setId(p.getId());
                    response.setName(p.getName());
                    response.setDescription(p.getDescription());
                    response.setPrice(p.getPrice());
                    return response;
                })
                .toList();
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }
}
