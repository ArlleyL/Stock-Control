package com.stock.stock_control.service.impl;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.exceptions.ConflictException;
import com.stock.stock_control.exceptions.EmptyObjectException;
import com.stock.stock_control.exceptions.NotFoundException;
import com.stock.stock_control.mapstruct.ProductMapper;
import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.Category;
import com.stock.stock_control.model.Product;
import com.stock.stock_control.model.StockMovement;
import com.stock.stock_control.model.User;
import com.stock.stock_control.repository.BatchRepository;
import com.stock.stock_control.repository.CategoryRepository;
import com.stock.stock_control.repository.ProductRepository;
import com.stock.stock_control.repository.StockMovementRepository;
import com.stock.stock_control.repository.UserRepository;
import com.stock.stock_control.request.ProductRequest;
import com.stock.stock_control.request.update.ProductReqUpdate;
import com.stock.stock_control.response.ProductResponse;
import com.stock.stock_control.response.StockMovementResponse;
import com.stock.stock_control.service.ProductService;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private BatchRepository batchRepository;
	@Autowired
	private StockMovementRepository movementRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private ProductMapper productMapper;
	
	@Override
	@Transactional(readOnly=true)
	public List<ProductResponse> allProduct(Boolean active){
		List<Product> products = productRepository.findAll();
		
		if(active != null) {
			products = productRepository.findByActive(active);
		}
		
		return productMapper.listOfProduct(products);
	}
	
	@Override
	@Transactional(readOnly=true)
	public ResponseEntity<ProductResponse> findProduct(Long idProduct) {
		Product product = productRepository.findById(idProduct).orElseThrow(()->new NotFoundException("Produto não encontrado"));
		return ResponseEntity.ok(productMapper.toResponse(product));
	}

	@Override
	@Transactional(readOnly=true)
	public ResponseEntity<List<ProductResponse>> findByCategory(String categoryName, Boolean active) {
		Category categoryByName = categoryRepository.findByName(categoryName);
		List<Product> productByCategory = productRepository.findByCategory(categoryByName);
		
		if(active != null) {
			productByCategory = productRepository.findByCategoryAndActive(categoryByName, active);
		}
		return ResponseEntity.ok(productMapper.listOfProduct(productByCategory));
	}
	@Override
	@Transactional
	public ResponseEntity<ProductResponse> saveNewProduct(ProductRequest dto, Long categoryId) {
		User user = userRepository.findByUsername("SeuMadruga");
		Category category = categoryRepository.findById(categoryId).orElseThrow(()->new NotFoundException("Categoria não encontrada"));
		Product sameNameProduct = productRepository.findByNameAndBrand(dto.getName(), dto.getBrand());
		
		StockMovement stockMovement = movementRepository.findByProductAndMovementType(sameNameProduct, StockMovementType.REMOVED);
		
		if(Objects.nonNull(sameNameProduct) && Objects.isNull(stockMovement)) {
			throw new ConflictException("Há um produto com o mesmo nome e marca");
		}
		if(category.getActive() == false) {
			throw new IllegalArgumentException("Não é possivel cadastrar um produto com a categoria desativada");
		}
		
		Product product = productMapper.toEntity(dto);
		product.setCategory(category);
		
		StockMovement movement = new StockMovement();
		movement.setMovementType(StockMovementType.CREATE);
		movement.setProduct(product);
		movement.setUser(user);
		movementRepository.save(movement);
		return ResponseEntity.ok(productMapper.toResponse(productRepository.save(product)));
	}
	
	@Override
	public ResponseEntity<ProductResponse> updateProduct(ProductReqUpdate req, Long id) {
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Produto não encontrado"));
		
		if(product.getActive().equals(false)) throw new IllegalStateException("Não é possivel atualizar o produto não disponivel para circulação");
		
		return ResponseEntity.ok(productMapper.toResponse(productRepository.save(productMapper.updateEntity(req, product))));
	}
	
	@Override
	@Transactional
	public ResponseEntity<ProductResponse> ativateProduct(Long id) {
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Nenhum produto encontrado"));
		Optional<StockMovement> productMovement = movementRepository.findTopByProductAndMovementTypeOrderByCreatedAtDesc(product, StockMovementType.REMOVED);
		
		if(!productMovement.isEmpty()) throw new IllegalStateException("Esse produto não pode ser ativado");
		
		if(product.getActive().equals(true)) throw new ConflictException("O produto está ativo");
		
		product.setActive(true);
		return ResponseEntity.ok(productMapper.toResponse(productRepository.save(product)));
	}
	@Override
	@Transactional
	public ResponseEntity<ProductResponse> deactivateProduct(Long id) {
		Product product = productRepository.findById(id).orElseThrow(()->new NotFoundException("Nenhum produto encontrado"));
		
		if(product.getActive().equals(false)) throw new ConflictException("O produto está desativado");
		
		product.setActive(false);
		return ResponseEntity.ok(productMapper.toResponse(productRepository.save(product)));
	}
	@Override
	@Transactional
	public ResponseEntity<StockMovementResponse> removeProduct(Long idProduct) {
		Product product = productRepository.findById(idProduct).orElseThrow(()->new NotFoundException("Produto não encontrado"));
		List<Batch> batches = batchRepository.findByProduct(product);
		User user = userRepository.findByUsername("SeuMadruga");
		
		if(batches.isEmpty()) {
			throw new EmptyObjectException("Não há nenhum lote cadastrado com o produto ");
		}
		for(Batch batch : batches) {
			batch.setActive(false);
			batchRepository.save(batch);
		}
		
		StockMovement movement = new StockMovement();
		movement.setMovementType(StockMovementType.REMOVED);
		movement.setProduct(product);
		movement.setUser(user);
		movementRepository.save(movement);
		
		product.setActive(false);
		productRepository.save(product);
		return ResponseEntity.noContent().build();
	}
	
}
