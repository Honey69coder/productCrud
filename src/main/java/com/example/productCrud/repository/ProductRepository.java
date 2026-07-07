package com.example.productCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productCrud.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
		
}
