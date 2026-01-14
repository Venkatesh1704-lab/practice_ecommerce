package com.ecommerce.aritha.repository;

import com.ecommerce.aritha.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {}