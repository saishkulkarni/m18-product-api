package com.jsp.productapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.productapi.entity.Product;
import com.jsp.productapi.exception.DataNotFoundException;
import com.jsp.productapi.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;

	public List<Product> getProducts() {
		List<Product> products = productRepository.findAll();
		if (products.isEmpty()) {
			throw new DataNotFoundException("No products found");
		}
		return products;
	}

}
