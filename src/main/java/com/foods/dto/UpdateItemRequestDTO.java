package com.foods.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateItemRequestDTO {
	
	private String itemName;
	
	private double price;
	
	private int stockQuantity;
	
	private double discount;
	
	private double rating;
	
}
