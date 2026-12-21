package com.stock.stock_control.service.impl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.stock.stock_control.exceptions.NotFoundException;
import com.stock.stock_control.mapstruct.UserMapper;
import com.stock.stock_control.model.User;
import com.stock.stock_control.repository.UserRepository;
import com.stock.stock_control.request.UserRequest;
import com.stock.stock_control.request.update.UserReqUpdate;
import com.stock.stock_control.response.UserResponse;
import com.stock.stock_control.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private UserMapper userMapper;

	@Override
	public ResponseEntity<List<UserResponse>> findAllAccounts() {
		return ResponseEntity.ok(userMapper.listOfUser(userRepository.findAll()));
	}

	@Override
	public ResponseEntity<UserResponse> findUserById(Long idUser) {
		User user = userRepository.findById(idUser).orElseThrow(()->new NotFoundException("Usuário não encontrado"));
		return ResponseEntity.ok(userMapper.toResponse(user));
	}

	@Override
	public ResponseEntity<UserResponse> createAccountUser(UserRequest req) {
		User userExists = userRepository.findByUsername(req.getUsername());
		
		if(Objects.nonNull(userExists)) {
			throw new IllegalArgumentException("username não disponível");
		}
		return ResponseEntity.ok(userMapper.toResponse(userRepository.save(userMapper.toEntity(req))));
	}

	@Override
	public ResponseEntity<UserResponse> updateAccountUser(UserReqUpdate req, Long idUser) {
		User user = userRepository.findById(idUser).orElseThrow(()->new NotFoundException("Usuário não encontrado"));
		User userExists = userRepository.findByUsername(req.getUsername());
		
		if(Objects.nonNull(userExists)) {
			throw new IllegalArgumentException("username não disponível");
		}
		
		userMapper.toUpdate(req, user);

		return ResponseEntity.ok(userMapper.toResponse(userRepository.save(user)));
	}

	@Override
	public ResponseEntity<Void> deleteAccountUser(Long idUser, String username) {
		User user = userRepository.findById(idUser).orElseThrow(()->new NotFoundException("Usuário não encontrado"));
		User ownerUser = userRepository.findByUsername(username);
		
		if(user != ownerUser) {
			throw new IllegalArgumentException("Não é permitido excluir a conta de outro usuário");
		}
		userRepository.delete(user);
		
		return ResponseEntity.noContent().build();
	}

}
