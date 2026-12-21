package com.stock.stock_control.mapstruct;

import java.util.List;

import org.mapstruct.Mapper;

import com.stock.stock_control.model.StockMovement;
import com.stock.stock_control.request.StockMovementRequest;
import com.stock.stock_control.response.StockMovementResponse;

@Mapper(componentModel="spring")
public interface StockMovementMapper {

	StockMovement toEntity(StockMovementRequest req);

	StockMovementResponse toResponse(StockMovement save);
	
	List<StockMovementResponse> responseList(List<StockMovement> movement);
	
}
