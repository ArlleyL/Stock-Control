package com.stock.stock_control.service.impl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.stock.stock_control.exceptions.ConflitException;
import com.stock.stock_control.exceptions.NotFoundException;
import com.stock.stock_control.mapstruct.CategoryMapper;
import com.stock.stock_control.model.Category;
import com.stock.stock_control.model.Product;
import com.stock.stock_control.repository.CategoryRepository;
import com.stock.stock_control.repository.ProductRepository;
import com.stock.stock_control.request.CategoryRequest;
import com.stock.stock_control.request.update.CategoryReqUpdate;
import com.stock.stock_control.response.CategoryResponse;
import com.stock.stock_control.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private CategoryMapper mapper;
	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public ResponseEntity<List<CategoryResponse>> AllCategories(){
		return ResponseEntity.ok(mapper.allCategory(categoryRepository.findAll()));
	}
	
	@Override
	public ResponseEntity<CategoryResponse> saveNewCategory(CategoryRequest dto) {
		List<Category> allCategories = categoryRepository.findAll();
		Category categorySameName = categoryRepository.findByName(dto.getName());
		
		if(Objects.nonNull(categorySameName)) throw new NotFoundException("Há uma categoría existente com esse nome");
		
		if(allCategories.size() >= 20) throw new IllegalArgumentException("Limite de categorías atingido");
		
		return ResponseEntity.ok(mapper.toResponse(categoryRepository.save(mapper.toEntity(dto))));
	}
	
	@Override
	public ResponseEntity<CategoryResponse> updateCategory(Long id, CategoryReqUpdate req){
		Category categoryExists = categoryRepository.findById(id).orElseThrow(()->new NotFoundException("Categoría não encontrada"));
		mapper.updateEntity(req, categoryExists);
		
		Category categorySameName = categoryRepository.findByName(req.getName());
		
		if(Objects.nonNull(categorySameName)) {
			throw new ConflitException("Há uma categoría existente com esse nome");
		}
		
		return ResponseEntity.ok(mapper.toResponse(categoryRepository.save(categoryExists)));
	}
	
	@Override
	public ResponseEntity<CategoryResponse> activateCategory(Long id) {
		Category category = categoryRepository.findById(id).orElseThrow(()->new NotFoundException("Categoria não encontrada"));
		
		if(category.getActive().equals(true)) throw new ConflitException("O produto já está ativo");
		
		category.setActive(true);
		
		return ResponseEntity.ok(mapper.toResponse(categoryRepository.save(category)));
	}

	@Override
	public ResponseEntity<CategoryResponse> deactivateCategory(Long id) {
		Category category = categoryRepository.findById(id).orElseThrow(()->new NotFoundException("Categoria não encontrada"));
		
		if(category.getActive().equals(false)) throw new ConflitException("O produto já está desativo");
		
		category.setActive(false);
		
		return ResponseEntity.ok(mapper.toResponse(categoryRepository.save(category)));
	}

	@Override
	public ResponseEntity<Void> deleteCategory(Long id) {
		Category categoryExist = categoryRepository.findById(id).orElseThrow(()->new NotFoundException("Categoría não encontrada"));
		List<Product> products = productRepository.findByCategory(categoryExist);
		
		if(!products.isEmpty()) {
			for(Product p : products) {
				p.setCategory(null);
			}
		}
		
		categoryRepository.delete(categoryExist);
		return ResponseEntity.noContent().build();
	}

}
