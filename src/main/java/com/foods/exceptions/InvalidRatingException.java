package com.foods.exceptions;

public class InvalidRatingException extends RuntimeException{

	public InvalidRatingException(String message){
		super(message);
	}
}
