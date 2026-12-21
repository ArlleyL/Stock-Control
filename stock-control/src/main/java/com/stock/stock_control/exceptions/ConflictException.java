package com.stock.stock_control.exceptions;

public class ConflictException extends IllegalStateException{

	public ConflictException(String msg){
		super(msg);
	}
}
