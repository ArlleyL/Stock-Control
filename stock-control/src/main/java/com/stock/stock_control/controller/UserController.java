package com.stock.stock_control.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stock.stock_control.request.UserRequest;
import com.stock.stock_control.request.update.UserReqUpdate;
import com.stock.stock_control.response.UserResponse;
import com.stock.stock_control.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/account")
@Tag(name="Registro de Contas de Usuário", description="registra usuários para gerenciam o estoque")
public class UserController {
	@Autowired
	private UserService userService;
	
	@GetMapping("/all")
	@Operation(summary="Listar Contas", description="lista todas as contas criadas")
	public ResponseEntity<List<UserResponse>> findAllAccounts(){
		return userService.findAllAccounts();
	}
	@GetMapping("/find/{idUser}")
	@Operation(summary="Encontrar Conta de Usuário", description="busca a conta dos usuário pelo id")
	public ResponseEntity<UserResponse> findUserById(@PathVariable Long idUser){
		return userService.findUserById(idUser);
	}
	@PostMapping("/create")
	@Operation(summary="Criar Conta de Usuário", description="cria uma nova conta com username unico")
	public ResponseEntity<UserResponse> createAccount(@RequestBody UserRequest req){
		return userService.createAccountUser(req);
	}
	@PatchMapping("/update/{idUser}")
	@Operation(summary="Atualizar Conta de Usuário", description="altera senha e usuario da conta")
	public ResponseEntity<UserResponse> updateAccount(@RequestBody UserReqUpdate req, @PathVariable Long idUser){
		return userService.updateAccountUser(req, idUser);
	}
	@DeleteMapping("/delete/{idUser}")
	@Operation(summary="Deletar Conta", description="exclui definitivamente a conta do usuário")
	public ResponseEntity<Void> deleteAccountUser(@PathVariable Long idUser, @RequestParam String username){
		return userService.deleteAccountUser(idUser, username);
	}
}
