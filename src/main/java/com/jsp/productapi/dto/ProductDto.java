package com.jsp.productapi.dto;

import lombok.Data;

@Data
public class ProductDto {
	private String title;
	private Double price;
	private String description;
	private String category;
	private Integer stock;
}
