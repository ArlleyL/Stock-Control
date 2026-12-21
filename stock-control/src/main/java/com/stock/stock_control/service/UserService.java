package com.stock.stock_control.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.stock.stock_control.request.UserRequest;
import com.stock.stock_control.request.update.UserReqUpdate;
import com.stock.stock_control.response.UserResponse;

public interface UserService {

	ResponseEntity<List<UserResponse>> findAllAccounts();

	ResponseEntity<UserResponse> findUserById(Long idUser);
	
	ResponseEntity<UserResponse> createAccountUser(UserRequest req);

	ResponseEntity<UserResponse> updateAccountUser(UserReqUpdate req, Long idUser);

	ResponseEntity<Void> deleteAccountUser(Long idUser, String username);

}
