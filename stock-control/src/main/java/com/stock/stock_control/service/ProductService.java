package com.stock.stock_control.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.stock.stock_control.request.ProductRequest;
import com.stock.stock_control.request.update.ProductReqUpdate;
import com.stock.stock_control.response.ProductResponse;

import jakarta.validation.Valid;

public interface ProductService {

	List<ProductResponse> allProduct();
	
	ResponseEntity<List<ProductResponse>> findByCategory(String categoryName);

	ResponseEntity<ProductResponse> saveNewProduct(@Valid ProductRequest dto, Long categoryId);
	
	ResponseEntity<ProductResponse> updateProduct(@Valid ProductReqUpdate req, Long id);
	
	ResponseEntity<ProductResponse> ativateProduct(Long id);

	ResponseEntity<ProductResponse> deactivateProduct(Long id);

	ResponseEntity<Void> deleteProduct(Long id);
	
}
