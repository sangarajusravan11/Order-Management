package com.foods.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddItemRequestDTO {
	
	private String itemName;
	
	private double price;
	
	private int stockQuantity;
	
	private double discount;
	
}
