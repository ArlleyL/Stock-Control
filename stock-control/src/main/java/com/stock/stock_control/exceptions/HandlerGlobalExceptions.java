package com.stock.stock_control.exceptions;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class HandlerGlobalExceptions {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handlerGlobalGenericException(Exception ex){
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.INTERNAL_SERVER_ERROR);
		body.put("erro", "erro desconhecido");
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Object> handlerNotFoundException(NotFoundException ex){
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.NOT_FOUND);
		body.put("erro", "recurso não encontrado");
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Object> handlerIllegalArgumentException(IllegalArgumentException ex){
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.BAD_REQUEST);
		body.put("erro", "argumento inválido");
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<Object> handlerIllegalStateException(IllegalArgumentException ex){
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.BAD_REQUEST);
		body.put("erro", "estado inlegal");
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<Object> handlerNotFoundException(ConflictException ex){
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.CONFLICT);
		body.put("erro", "coflito de dados");
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.CONFLICT);
	}
	@ExceptionHandler(EmptyObjectException.class)
	public ResponseEntity<Object> handlerEmptyObjectException(EmptyObjectException ex){
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.NO_CONTENT);
		body.put("erro", "Objeto Vazio");
		body.put("message", ex.getMessage());
		
		return new ResponseEntity<>(body, HttpStatus.NO_CONTENT);
	}
	
}
