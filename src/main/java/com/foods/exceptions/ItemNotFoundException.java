package com.foods.exceptions;

public class ItemNotFoundException extends RuntimeException{
	public ItemNotFoundException(String message){
		super(message);
	}

}
