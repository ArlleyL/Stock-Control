package com.stock.stock_control.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stock.stock_control.model.Batch;
import com.stock.stock_control.model.Product;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long>{

	List<Batch> findByProduct(Product product);
	
	List<Batch> findByProductAndActiveAndQuantityCurrentyGreaterThan(Product product, Boolean active, Integer i);
	
	List<Batch> findByProductAndActive(Product product, Boolean active);

	Batch findByBatchNumberAndProduct(String batchNumber, Product product);
	
	List<Batch> findByActive(Boolean active);
	
}
