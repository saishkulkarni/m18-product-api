package com.jsp.productapi.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.jsp.productapi.dto.ProductDto;
import com.jsp.productapi.entity.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(source = "title", target = "name")
	@Mapping(source = "stock", target = "quantity")
	@Mapping(target = "price",expression = "java(productDto.getPrice()*89)")
	public Product toEntity(ProductDto productDto);

	public List<Product> toEntityList(List<ProductDto> productDtos);
}