package com.javaexpress.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.javaexpress.dto.ProductRequestDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.models.Product;
import com.javaexpress.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
		log.info("ProductServiceImpl addProduct {} ",productRequestDto.getName());
		Product product = new Product();
		BeanUtils.copyProperties(productRequestDto, product);
		
		Product dbProduct = productRepository.save(product);
		return mapToDto(dbProduct);
	}
	
	
	public ProductResponseDto mapToDto(Product product) {
		ProductResponseDto response = new ProductResponseDto();
		BeanUtils.copyProperties(product, response);
		return response;
	}

	@Override
	public boolean isProductExits(Long productId) {
		return productRepository.existsById(productId);
	}

	@Override
	public ProductResponseDto getProductById(Long productId) {
		return productRepository.findById(productId)
				.map(p -> mapToDto(p)) // ::
				.orElseThrow(() -> new RuntimeException("Product Not Found in DB"));
	}

	@Override
    public ProductResponseDto findProduct(String productName) {
        return productRepository.findByNameIgnoreCase(productName)
        		.map(p -> mapToDto(p))
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Product not found: " + productName
                        )
                );
    }
	
	@Override
	public List<ProductResponseDto> findAll() {
	    return productRepository.findAll()
	            .stream()
	            .map(this::mapToDto)
	            .toList();
	}
	
}
