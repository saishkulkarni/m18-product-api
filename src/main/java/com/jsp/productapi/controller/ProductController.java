package com.jsp.productapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.productapi.entity.Product;
import com.jsp.productapi.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	@Autowired
	ProductService productService;

	@GetMapping
	@Operation(summary = "Get all products", description = "Retrieve a list of all products")
	public List<Product> getProducts(@RequestParam(defaultValue = "1") int page,
			@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "false") boolean desc) {
		return productService.getProducts(page, size, sortBy, desc);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Create a new product", description = "Add a new product to the inventory")
	public Product saveProduct(@RequestBody Product product) {
		return productService.saveProduct(product);
	}

	@PostMapping("/test")
	@Operation(summary = "Test endpoint", description = "A test endpoint to verify the controller is working")
	public List<Product> testEndpoint() {
		return productService.saveMultipleProducts();
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get product by ID", description = "Retrieve a product by its unique ID")
	public Product getProductById(@PathVariable Long id) {
		return productService.getProductById(id);
	}

	@GetMapping("/name/{name}")
	@Operation(summary = "Get product by Name", description = "Retrieve a product by its unique Name")
	public List<Product> getProductByName(@PathVariable String name) {
		return productService.getProductByName(name);
	}

	@GetMapping("/category/{category}")
	@Operation(summary = "Get products by Category", description = "Retrieve products by their category")
	public List<Product> getProductsByCategory(@PathVariable String category) {
		return productService.getProductsByCategory(category);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Delete product by ID", description = "Delete a product by its unique ID")
	public void deleteProductById(@PathVariable Long id) {
		productService.deleteProductById(id);
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update product by ID", description = "Update a product's details by its unique ID")
	public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
		return productService.updateProduct(id, product);
	}

	@PatchMapping("/{id}")
	@Operation(summary = "Partially update product by ID", description = "Partially update a product's details by its unique ID")
	public Product partiallyUpdateProduct(@PathVariable Long id, @RequestBody Product product) {
		return productService.partiallyUpdateProduct(id, product);
	}
}
