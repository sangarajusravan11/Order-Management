package com.foods.service;

import org.springframework.stereotype.Service;

import com.foods.dto.OrderResponseDTO;
import com.foods.dto.PlaceOrderRequestDTO;

@Service
public interface OrderService {
	
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO orderRequestDTO);
}
