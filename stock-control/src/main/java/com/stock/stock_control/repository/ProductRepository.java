package com.stock.stock_control.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stock.stock_control.model.Category;
import com.stock.stock_control.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

	List<Product> findByCategory(Category categoryExist);

	Product findByNameAndBrand(String name, String brand);

	List<Product> findByActive(Boolean active);

	List<Product> findByCategoryAndActive(Category categoryByName, Boolean active);

}
