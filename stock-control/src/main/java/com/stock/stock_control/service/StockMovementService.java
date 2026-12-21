package com.stock.stock_control.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.request.StockMovementRequest;
import com.stock.stock_control.response.StockMovementResponse;

import jakarta.validation.Valid;

public interface StockMovementService {
	
	Page<StockMovementResponse> findAll(Pageable pageable);
	
	ResponseEntity<List<StockMovementResponse>> findMovementProduct(Long idProduct, StockMovementType movementType);
	
	ResponseEntity<List<StockMovementResponse>> findMovementBatch(Long idBatch, StockMovementType movementType);
	
	ResponseEntity<List<StockMovementResponse>> outProductByBatch(StockMovementRequest req, Long idProduct);

	ResponseEntity<StockMovementResponse> insertProductInBatch(@Valid StockMovementRequest req, Long idBatch);
	
	ResponseEntity<StockMovementResponse> ajustQuantityBatch(@Valid StockMovementRequest req, Long idBatch);

}
