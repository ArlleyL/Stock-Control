package com.stock.stock_control.mapstruct;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.stock.stock_control.model.Batch;
import com.stock.stock_control.request.BatchRequest;
import com.stock.stock_control.request.update.BatchReqUpdate;
import com.stock.stock_control.response.BatchResponse;

@Mapper(componentModel="spring")
public interface BatchMapper {
	
	List<BatchResponse> findAllBatches(List<Batch> list);
	
	@Mapping(target="idBatch", ignore=true)
	Batch toEntity(BatchRequest req);
	
	@BeanMapping(
	        nullValuePropertyMappingStrategy =
	            NullValuePropertyMappingStrategy.IGNORE
	    )
	Batch updateBatch(BatchReqUpdate req, @MappingTarget Batch batch);

	BatchResponse toResponse(Batch batch);

	
	
	
}
