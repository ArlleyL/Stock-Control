package com.stock.stock_control.service.impl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.stock.stock_control.exceptions.ConflitException;
import com.stock.stock_control.exceptions.NotFoundException;
import com.stock.stock_control.mapstruct.ProductMapper;
import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.Category;
import com.stock.stock_control.model.Product;
import com.stock.stock_control.repository.BatchRepository;
import com.stock.stock_control.repository.CategoryRepository;
import com.stock.stock_control.repository.ProductRepository;
import com.stock.stock_control.request.ProductRequest;
import com.stock.stock_control.request.update.ProductReqUpdate;
import com.stock.stock_control.response.ProductResponse;
import com.stock.stock_control.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private BatchRepository batchRepository;
	@Autowired
	private ProductMapper mapper;
	
	@Override
	public List<ProductResponse> allProduct(){
		return mapper.listOfProduct(productRepository.findAll());
	}
	@Override
	public ResponseEntity<List<ProductResponse>> findByCategory(String categoryName) {
		Category categoryByName = categoryRepository.findByName(categoryName);
		return ResponseEntity.ok(mapper.listOfProduct(productRepository.findByCategory(categoryByName)));
	}

	@Override
	public ResponseEntity<ProductResponse> saveNewProduct(ProductRequest dto, Long categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(()->new NotFoundException("Catgoria não encontrada"));
		Product sameNameProduct = productRepository.findByNameAndBrand(dto.getName(), dto.getBrand());
		
		if(Objects.nonNull(sameNameProduct)) {
			throw new ConflitException("Há um produto com o mesmo nome e marca");
		}
		
		Product product = mapper.toEntity(dto);
		product.setCategory(category);
		
		return ResponseEntity.ok(mapper.toResponse(productRepository.save(product)));
	}
	
	@Override
	public ResponseEntity<ProductResponse> updateProduct(ProductReqUpdate req, Long id) {
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Produto não encontrado"));
		
		return ResponseEntity.ok(mapper.toResponse(productRepository.save(mapper.updateEntity(req, product))));
	}
	
	@Override
	public ResponseEntity<ProductResponse> ativateProduct(Long id) {
		
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Nenhum produto encontrado"));
		
		if(product.getActive().equals(true)) throw new ConflitException("O produto está ativo");
		
		product.setActive(true);
		return ResponseEntity.ok(mapper.toResponse(productRepository.save(product)));
	}
	@Override
	public ResponseEntity<ProductResponse> deactivateProduct(Long id) {
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Nenhum produto encontrado"));
		
		if(product.getActive().equals(false)) throw new ConflitException("O produto está ativo");
		
		product.setActive(false);
		return ResponseEntity.ok(mapper.toResponse(productRepository.save(product)));
	}

	@Override
	public ResponseEntity<Void> deleteProduct(Long id) {
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Produto não encontrado"));
		List<Batch> batches = batchRepository.findByProduct(product);
		
		if(!batches.isEmpty()) {
			for(Batch batch : batches) {
				batchRepository.delete(batch);
			}
		}
		
		productRepository.delete(product);
		
		return ResponseEntity.noContent().build();
	}
	
}
