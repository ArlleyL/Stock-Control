package com.stock.stock_control.mapstruct;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.stock.stock_control.model.Category;
import com.stock.stock_control.request.CategoryRequest;
import com.stock.stock_control.request.update.CategoryReqUpdate;
import com.stock.stock_control.response.CategoryResponse;

@Mapper(componentModel="spring")
public interface CategoryMapper {
	
	@Mapping(target="idCategory", ignore=true)
	Category toEntity(CategoryRequest request);
	Category updateEntity(CategoryReqUpdate req, @MappingTarget Category category);

	CategoryResponse toResponse(Category category);
	
	//@Mapping(source="idCategory", target="idCategory")
	List<CategoryResponse> allCategory(List<Category> categories);
	
	
}
