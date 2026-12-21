package com.stock.stock_control.mapstruct;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.stock.stock_control.model.Product;
import com.stock.stock_control.request.ProductRequest;
import com.stock.stock_control.request.update.ProductReqUpdate;
import com.stock.stock_control.response.ProductResponse;

@Mapper(componentModel="spring")
public interface ProductMapper {
	
	@Mapping(target="idProduct", ignore=true)
	Product toEntity(ProductRequest dto);
	
	@BeanMapping(
	        nullValuePropertyMappingStrategy =
	            NullValuePropertyMappingStrategy.IGNORE
	    )
	Product updateEntity(ProductReqUpdate req, @MappingTarget Product product);
	
	ProductResponse toResponse(Product product);

	List<ProductResponse> listOfProduct(List<Product> all);
}
