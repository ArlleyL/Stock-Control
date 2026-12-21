package com.stock.stock_control.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.stock.stock_control.request.BatchRequest;
import com.stock.stock_control.request.update.BatchReqUpdate;
import com.stock.stock_control.response.BatchResponse;

import jakarta.validation.Valid;

public interface BatchService {
	
	ResponseEntity<List<BatchResponse>> listAllBatches(Boolean active);

	ResponseEntity<BatchResponse> findBatch(Long idBatch);
	
	ResponseEntity<List<BatchResponse>> listAllBatchesByProduct(Long idProduct, Boolean active);

	ResponseEntity<BatchResponse> batchRegister(@Valid BatchRequest req, Long idProduct);

	ResponseEntity<BatchResponse> updateBatch(@Valid BatchReqUpdate req, Long idBatch);
	
	ResponseEntity<BatchResponse> activateBatch(Long idBatch);

	ResponseEntity<BatchResponse> deactivateBatch(Long idBatch);
	
	ResponseEntity<Void> removeBatch(Long idBatch);


}
