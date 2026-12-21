package com.stock.stock_control.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stock.stock_control.enumerate.StockMovementType;
import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.Product;
import com.stock.stock_control.model.StockMovement;

@Repository
public interface StockMovementRepository extends JpaRepository<StockMovement, Long>{

	List<StockMovement> findByBatch(Batch batch);
	
	List<StockMovement> findByMovementTypeAndProduct(StockMovementType movementType, Product product);
	
	Optional<StockMovement> findTopByBatchAndMovementTypeOrderByCreatedAtDesc(Batch batch,
			StockMovementType movementType);
	
	StockMovement findByBatchAndMovementType(Batch batch, StockMovementType movementType);
	
	List<StockMovement> findByProduct(Product product);
	
	StockMovement findByProductAndMovementType(Product product, StockMovementType movementType);
	
	Optional<StockMovement> findTopByProductAndMovementTypeOrderByCreatedAtDesc(Product product,
			StockMovementType movementType);
	
	List<StockMovement> findByMovementTypeAndBatch(StockMovementType movementType, Batch batch);

}
