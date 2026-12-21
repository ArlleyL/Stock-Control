package com.stock.stock_control.mapstruct;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.stock.stock_control.model.User;
import com.stock.stock_control.request.UserRequest;
import com.stock.stock_control.request.update.UserReqUpdate;
import com.stock.stock_control.response.UserResponse;

@Mapper(componentModel="spring")
public interface UserMapper {
	
	User toEntity(UserRequest req);
	
	@BeanMapping(
	        nullValuePropertyMappingStrategy =
	            NullValuePropertyMappingStrategy.IGNORE
	    )
	User toUpdate(UserReqUpdate req, @MappingTarget User user);
	
	UserResponse toResponse(User user);
	
	List<UserResponse> listOfUser(List<User> users);
}
