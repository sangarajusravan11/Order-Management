package com.foods.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foods.dto.OrderItemResponseDTO;
import com.foods.dto.OrderResponseDTO;
import com.foods.dto.PlaceOrderRequestDTO;
import com.foods.service.OrderService;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/orders")
public class OrderController {
	@Autowired
	OrderService orderService;
	

	@PostMapping
	public OrderResponseDTO placeOder(@RequestBody PlaceOrderRequestDTO orderRequestDTO){
		return orderService.placeOrder(orderRequestDTO);
	}
	
}

