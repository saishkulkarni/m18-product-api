package com.jsp.productapi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import com.jsp.productapi.dto.DummyProduct;
import com.jsp.productapi.dto.ProductDto;
import com.jsp.productapi.entity.Product;
import com.jsp.productapi.exception.DataExistsException;
import com.jsp.productapi.exception.DataNotFoundException;
import com.jsp.productapi.mapper.ProductMapper;
import com.jsp.productapi.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;
	private final RestTemplate restTemplate;
	private final RestClient restClient;
	private final ProductMapper productMapper;

	public List<Product> getProducts(int page, int size, String sortBy, boolean desc) {
		Pageable pageable = PageRequest.of(page - 1, size,
				desc ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending());
		List<Product> products = productRepository.findAll(pageable).getContent();
		if (products.isEmpty()) {
			throw new DataNotFoundException("No products found");
		}
		return products;
	}

	public Product saveProduct(Product product) {
		if (productRepository.existsByName(product.getName()))
			throw new DataExistsException("Product with name " + product.getName() + " already exists");
		return productRepository.save(product);
	}

	public Product getProductById(Long id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new DataNotFoundException("Product with id " + id + " not found"));
	}

	public List<Product> getProductByName(String name) {
		List<Product> products = productRepository.findByNameContaining(name);
		if (products.isEmpty()) {
			throw new DataNotFoundException("Product with name " + name + " not found");
		}
		return products;
	}

	public List<Product> getProductsByCategory(String category) {
		List<Product> products = productRepository.findByCategory(category);
		if (products.isEmpty()) {
			throw new DataNotFoundException("No products found in category " + category);
		}
		return products;
	}

	public void deleteProductById(Long id) {
		productRepository.findById(id)
				.orElseThrow(() -> new DataNotFoundException("Product with id " + id + " not found"));
		productRepository.deleteById(id);
	}

	public Product updateProduct(Long id, Product product) {
		productRepository.findById(id)
				.orElseThrow(() -> new DataNotFoundException("Product with id " + id + " not found"));

		product.setId(id);
		return productRepository.save(product);
	}

	public Product partiallyUpdateProduct(Long id, Product product) {
		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() -> new DataNotFoundException("Product with id " + id + " not found"));
		if (product.getName() != null) {
			existingProduct.setName(product.getName());
		}
		if (product.getPrice() != 0) {
			existingProduct.setPrice(product.getPrice());
		}
		if (product.getDescription() != null) {
			existingProduct.setDescription(product.getDescription());
		}
		if (product.getQuantity() != 0) {
			existingProduct.setQuantity(product.getQuantity());
		}
		if (product.getCategory() != null) {
			existingProduct.setCategory(product.getCategory());
		}
		return productRepository.save(existingProduct);
	}

	public List<Product> saveMultipleProducts() {

		DummyProduct data = restClient.get().uri("https://dummyjson.com/products").retrieve().body(DummyProduct.class);

		ProductDto[] productDtos = data.getProducts();
		if (productDtos == null || productDtos.length == 0) {
			throw new DataNotFoundException("No products found from external API");
		} else {
			List<Product> products = new ArrayList<Product>();
			for (ProductDto dto : productDtos) {
				if (!productRepository.existsByName(dto.getTitle())) {
					Product product = productMapper.toEntity(dto);
					products.add(productRepository.save(product));
				}
			}
			return products;
		}

	}

}
