package com.stock.stock_control.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.exceptions.ConflictException;
import com.stock.stock_control.exceptions.EmptyObjectException;
import com.stock.stock_control.exceptions.NotFoundException;
import com.stock.stock_control.mapstruct.StockMovementMapper;
import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.Product;
import com.stock.stock_control.model.StockMovement;
import com.stock.stock_control.model.User;
import com.stock.stock_control.repository.BatchRepository;
import com.stock.stock_control.repository.ProductRepository;
import com.stock.stock_control.repository.StockMovementRepository;
import com.stock.stock_control.repository.UserRepository;
import com.stock.stock_control.request.StockMovementRequest;
import com.stock.stock_control.response.StockMovementResponse;
import com.stock.stock_control.service.StockMovementService;

import jakarta.validation.Valid;

@Service
public class StockMovementServiceImpl implements StockMovementService{
	@Autowired
	private StockMovementRepository movementRepository;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private BatchRepository batchRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private StockMovementMapper movementMapper;
	
	@Override
	@Transactional(readOnly=true)
	public Page<StockMovementResponse> findAll(Pageable pageable) {
		Page<StockMovement> stockMovement = movementRepository.findAll(pageable);
		
		return stockMovement.map(movementMapper :: toResponse);
	}
	
	@Override
	@Transactional(readOnly=true)
	public ResponseEntity<List<StockMovementResponse>> findMovementProduct(Long idProduct, StockMovementType movementType) {
		Product product = productRepository.findById(idProduct).orElseThrow(()->new NotFoundException("produto não encontrado"));
		List<StockMovement> movement = movementRepository.findByProduct(product);
		
		if(movementType != null) {
			movement = movementRepository.findByMovementTypeAndProduct(movementType, product);
		}
		
		return ResponseEntity.ok(movementMapper.responseList(movement));
	}
	
	@Override
	@Transactional(readOnly=false)
	public ResponseEntity<List<StockMovementResponse>> findMovementBatch(Long idBatch, StockMovementType movementType) {
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()->new NotFoundException("lote não encontrado"));
		List<StockMovement> movement = movementRepository.findByMovementTypeAndBatch(movementType, batch);
		
		if(movementType != null) {
			movement = movementRepository.findByMovementTypeAndBatch(movementType, batch);
		}
		
		return ResponseEntity.ok(movementMapper.responseList(movement));
	}
	
	@Override
	@Transactional
	public ResponseEntity<StockMovementResponse> insertProductInBatch(@Valid StockMovementRequest req, Long idBatch) {
		User user = userRepository.findByUsername("SeuMadruga");
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()->new NotFoundException("Lote não encontrado"));
		
		/*if(batch.getActive() == false || batch.getProduct().getActive() == false || batch.getProduct().getCategory().getActive() == false) {
			throw new IllegalStateException("há algo pertecente ao lote está desativado");
		}*/
		
		if(batch.getQuantityCurrenty() != 0) {
			throw new IllegalStateException("é necessário que o lote esteja vázio para inserir produtos");
		}
		
		batch.setQuantityCurrenty(req.getQuantity());
		
		StockMovement movement = movementMapper.toEntity(req);
		movement.setUser(user);
		movement.setBatch(batch);
		movement.setMovementType(StockMovementType.IN);
		
		return ResponseEntity.ok(movementMapper.toResponse(movementRepository.save(movement)));
	}

	@Override
	@Transactional
	public ResponseEntity<List<StockMovementResponse>> outProductByBatch(StockMovementRequest req, Long idProduct) {
		Product product = productRepository.findById(idProduct).orElseThrow(()->new NotFoundException("Produto não encontrado"));
		
		/*if(product.getActive() == false || product.getCategory().getActive() == false) {
			throw new IllegalStateException("há algo pertecente ao lote está desativado");
		}*/
			
		List<Batch> batches = batchRepository.findByProductAndActiveAndQuantityCurrentyGreaterThan(product, true, 0);
		User user = userRepository.findByUsername("SeuMadruga");
		
		if(batches.isEmpty()) {
			throw new EmptyObjectException("Não existem lotes disponíveis para retirada");
		}
		
		int totalStock = batches.stream()
	            .mapToInt(Batch::getQuantityCurrenty)
	            .sum();
		
		if (req.getQuantity() > totalStock) {
	        throw new ConflictException("Estoque insuficiente para realizar a retirada");
	    }
		
		PriorityQueue<Batch> exitQueue = new PriorityQueue<>(Comparator.comparing(Batch::getExpirationDate));
		exitQueue.addAll(batches);
		
		int quantity = req.getQuantity();
		
		 //List<StockMovementResponse> responses = new ArrayList<>();
		
		while(quantity > 0) {
			Batch batch = exitQueue.poll();
			
			if (batch == null) {
	            throw new ConflictException("Não existem lotes suficientes");
	        }
			
			int removing = Math.min(quantity, batch.getQuantityCurrenty());
			batch.setQuantityCurrenty(batch.getQuantityCurrenty() - removing);
			
			batchRepository.save(batch);
			
			StockMovement movement = movementMapper.toEntity(req);
	        movement.setUser(user);
	        movement.setBatch(batch);
	        movement.setProduct(product);
	        movement.setQuantity(removing);

	        movementRepository.save(movement);

	        //responses.add(mapper.toResponse(savedMovement));

	        quantity -= removing;
		}
		
		return ResponseEntity.noContent().build();
	}

	@Override
	@Transactional
	public ResponseEntity<StockMovementResponse> ajustQuantityBatch(@Valid StockMovementRequest req, Long idBatch) {
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()->new NotFoundException("Lote não encontrado"));
		User user = userRepository.findByUsername("SeuMadruga");
		
		batch.setQuantityCurrenty(req.getQuantity());
		
		StockMovement movement = movementMapper.toEntity(req);
		movement.setBatch(batch);
		movement.setProduct(batch.getProduct());
		movement.setMovementType(StockMovementType.ADJUSTMENT);
		movement.setUser(user);
		
		batchRepository.save(batch);
		
		return ResponseEntity.ok(movementMapper.toResponse(movementRepository.save(movement)));
	}


}
