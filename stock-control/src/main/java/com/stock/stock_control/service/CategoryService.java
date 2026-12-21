package com.stock.stock_control.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.stock.stock_control.request.CategoryRequest;
import com.stock.stock_control.request.update.CategoryReqUpdate;
import com.stock.stock_control.response.CategoryResponse;

import jakarta.validation.Valid;

public interface CategoryService {

	ResponseEntity<List<CategoryResponse>> AllCategories(Boolean active);
	
	ResponseEntity<CategoryResponse> findCategoryById(Long idCategory);
	
	ResponseEntity<CategoryResponse> saveNewCategory(CategoryRequest dto);

	ResponseEntity<CategoryResponse> updateCategory(Long id, @Valid CategoryReqUpdate dto);
	
	ResponseEntity<CategoryResponse> activateCategory(Long id);

	ResponseEntity<CategoryResponse> deactivateCategory(Long id);

	ResponseEntity<Void> deleteCategory(Long id);


	
}
