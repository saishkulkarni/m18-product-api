package com.jsp.productapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.productapi.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
