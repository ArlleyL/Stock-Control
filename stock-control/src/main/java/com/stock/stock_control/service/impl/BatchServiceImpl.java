package com.stock.stock_control.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.stock.stock_control.repository.BatchRepository;
import com.stock.stock_control.repository.ProductRepository;
import com.stock.stock_control.repository.StockMovementRepository;
import com.stock.stock_control.repository.UserRepository;
import com.stock.stock_control.request.BatchRequest;
import com.stock.stock_control.request.update.BatchReqUpdate;
import com.stock.stock_control.response.BatchResponse;
import com.stock.stock_control.service.BatchService;
import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.exceptions.ConflictException;
import com.stock.stock_control.exceptions.NotFoundException;
import com.stock.stock_control.mapstruct.BatchMapper;
import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.Product;
import com.stock.stock_control.model.StockMovement;
import com.stock.stock_control.model.User;

import jakarta.validation.Valid;

@Service
public class BatchServiceImpl implements BatchService{
	
	@Autowired
	private BatchRepository batchRepository;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private StockMovementRepository movementRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private BatchMapper batchMapper;
	
	@Override
	@Transactional(readOnly=true)
	public ResponseEntity<List<BatchResponse>> listAllBatches(Boolean active) {
		List<Batch> batches = batchRepository.findAll();
		
		if(active != null) {
			batches = batchRepository.findByActive(active);
		}
		
		return ResponseEntity.ok(batchMapper.findAllBatches(batches));
	}

	@Override
	@Transactional(readOnly=true)
	public ResponseEntity<BatchResponse> findBatch(Long idBatch) {
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()->new NotFoundException("Nenhum lote encontrado"));
		return ResponseEntity.ok(batchMapper.toResponse(batch));
	}

	@Override
	@Transactional(readOnly=true)
	public ResponseEntity<List<BatchResponse>> listAllBatchesByProduct(Long idProduct, Boolean active) {
		Product product = productRepository.findById(idProduct).orElseThrow(()->new NotFoundException("Nenhum produto foi encontrado"));
		List<Batch> batchesByProduct = batchRepository.findByProduct(product);
		
		if(active != null) {
			batchesByProduct = batchRepository.findByProductAndActive(product, active);
		}
		
		return ResponseEntity.ok(batchMapper.findAllBatches(batchesByProduct));
	}

	@Override
	@Transactional
	public ResponseEntity<BatchResponse> batchRegister(@Valid BatchRequest req, Long idProduct) {
		User user = userRepository.findByUsername("SeuMadruga");
		Product product = productRepository.findById(idProduct).orElseThrow(()->new NotFoundException("Nenhum produto foi encontrado"));
		
		/*if(product.getActive() == false || product.getCategory().getActive() == false) {
			throw new IllegalStateException("o lote não pode ser registrado em um produto ou categoria fora de circulação");
		}*/
		
		Batch batchExists = batchRepository.findByBatchNumberAndProduct(req.getBatchNumber(), product);
		StockMovement stockMovement = movementRepository.findByBatchAndMovementType(batchExists, StockMovementType.REMOVED);
		
		if(Objects.nonNull(batchExists) && Objects.isNull(stockMovement)) {
			throw new ConflictException("Há um lote do mesmo produto existente com o mesmo número");
		}
		
		if(req.getReceivedAt() != null) {
			if(req.getReceivedAt().isAfter(LocalDateTime.now().plusDays(1)) || req.getReceivedAt().isBefore(LocalDateTime.now().minusDays(5))) {
				throw new IllegalArgumentException("O lote deve ser cadastrado máximo 5 dias no passado e no máximo 1 dia no futuro");
			};
		}
		
		Batch batch = batchMapper.toEntity(req);
		batch.setProduct(product);
		
		StockMovement movement = new StockMovement();
		movement.setBatch(batch);
		movement.setProduct(product);
		movement.setMovementType(StockMovementType.CREATE);
		movement.setUser(user);
		
		movementRepository.save(movement);
		
		return ResponseEntity.ok(batchMapper.toResponse(batchRepository.save(batch)));
	}

	@Override
	@Transactional
	public ResponseEntity<BatchResponse> updateBatch(@Valid BatchReqUpdate req, Long idBatch) {
		User user = userRepository.findByUsername("SeuMadruga");
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()-> new NotFoundException("Lote não encontrado"));
		
		//if(batch.getProduct().getActive() == false) throw new IllegalArgumentException("Não é possivel atualizar o produto não disponivel para circulação");
		
		Batch outherBatch = batchRepository.findByBatchNumberAndProduct(req.getBatchNumber(), batch.getProduct());
		StockMovement stockMovement = movementRepository.findByBatchAndMovementType(outherBatch, StockMovementType.REMOVED);
		
		if(Objects.nonNull(outherBatch) && Objects.isNull(stockMovement)) {
			throw new ConflictException("Há um lote do mesmo produto existente com o mesmo número");
		}
		
		if(req.getReceivedAt() != null) {
			if(req.getReceivedAt().isAfter(LocalDateTime.now().plusDays(1)) || req.getReceivedAt().isBefore(LocalDateTime.now().minusDays(5))) {
				throw new IllegalArgumentException("O lote deve ser cadastrado máximo 5 dias no passado e no máximo 1 dia no futuro");
			};
		}
		
		batchMapper.updateBatch(req, batch);
		
		StockMovement movement = new StockMovement();
		movement.setBatch(batch);
		movement.setProduct(batch.getProduct());
		movement.setMovementType(StockMovementType.ADJUSTMENT);
		movement.setUser(user);
		
		movementRepository.save(movement);;
		
		return ResponseEntity.ok(batchMapper.toResponse(batchRepository.save(batch)));
	}

	@Override
	public ResponseEntity<BatchResponse> activateBatch(Long idBatch) {
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()-> new NotFoundException("Lote não encontrado"));
		
		Optional<StockMovement> productMovement = movementRepository.findTopByBatchAndMovementTypeOrderByCreatedAtDesc(batch, StockMovementType.REMOVED);
		
		if(!productMovement.isEmpty()) throw new IllegalStateException("Esse produto não pode ser ativado");
		
		if(batch.getActive().equals(true)) throw new ConflictException("o lote já está ativo");
		
		batch.setActive(true);
		
		return ResponseEntity.ok(batchMapper.toResponse(batchRepository.save(batch)));
	}

	@Override
	public ResponseEntity<BatchResponse> deactivateBatch(Long idBatch) {
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()-> new NotFoundException("Lote não encontrado"));
		
		if(batch.getActive().equals(false)) throw new ConflictException("o lote já está desativado");
		
		batch.setActive(false);
		
		return ResponseEntity.ok(batchMapper.toResponse(batchRepository.save(batch)));
	}

	@Override
	public ResponseEntity<Void> removeBatch(Long idBatch) {
		Batch batch = batchRepository.findById(idBatch).orElseThrow(()->new NotFoundException("lote não encontrado"));
		User user = userRepository.findByUsername("SeuMadruga");
		
		batch.setActive(false);
		
		StockMovement movement = new StockMovement();
		movement.setBatch(batch);
		movement.setMovementType(StockMovementType.REMOVED);
		movement.setUser(user);
		
		batchRepository.save(batch);
		return ResponseEntity.noContent().build();
	}

}
