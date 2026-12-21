package com.javaexpress.service;

import java.util.List;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.models.Product;

public interface ProductService {

	ProductResponseDto addProduct(ProductRequestDto productRequestDto);
	
	boolean isProductExits(Long productId);
	
	ProductResponseDto getProductById(Long productId);
	
	ProductResponseDto findProduct(String productName);
	
	List<ProductResponseDto> findAll();
}
