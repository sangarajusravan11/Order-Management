package com.foods.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foods.dao.ItemRepository;
import com.foods.dao.OrderRepository;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.OrderItemRequestDTO;
import com.foods.dto.OrderItemResponseDTO;
import com.foods.dto.OrderResponseDTO;
import com.foods.dto.PlaceOrderRequestDTO;
import com.foods.model.Item;
import com.foods.model.Order;
import com.foods.model.OrderItem;
import com.foods.service.OrderService;

@Service
public class OrderSerivevImpl implements OrderService{
	@Autowired
	ItemRepository itemRepository;
	@Autowired
	OrderRepository orderRepository;
	
	@Override
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO orderRequestDTO) {
		
		List<OrderItemRequestDTO> orderItemRequestList = orderRequestDTO.getOrderItemRequestList();
		
		Order order = new Order();
		List<OrderItem> orderItemsList = new ArrayList<>();
		
		double finalOrderPrice=0;
		
		for(OrderItemRequestDTO orderItemDTO : orderItemRequestList){
			Item item = itemRepository.findById(orderItemDTO.getItemId()).get();
			
			OrderItem orderItem = new OrderItem();
			
			orderItem.setItem(item);
			orderItem.setQuantity(orderItemDTO.getQuantity());
			double itemPrice = item.getPrice() * orderItemDTO.getQuantity();
			finalOrderPrice += itemPrice;
			
			orderItem.setPrice(itemPrice);
			orderItem.setOrder(order);
			
			
			orderItemsList.add(orderItem); 
		
		}
		order.setOrderItems(orderItemsList);
		order.setPrice(finalOrderPrice);
		
		
		Order savedOrder = orderRepository.save(order);
		
		OrderResponseDTO orderResponseDTO= new OrderResponseDTO();
		
		List<OrderItemResponseDTO> orderItemResponseDTOs = new ArrayList<>();
		
		List<OrderItem> orderItems = savedOrder.getOrderItems();
		
		for(OrderItem orderItem : orderItems){
			
			OrderItemResponseDTO orderItemResponseDTO= new OrderItemResponseDTO();
			
			orderItemResponseDTO.setItemName(orderItem.getItem().getItemName());
			orderItemResponseDTO.setQuantity(orderItem.getQuantity());
			orderItemResponseDTO.setPrice(orderItem.getItem().getPrice());
			orderItemResponseDTO.setSubTotal(orderItem.getPrice());
			
			orderItemResponseDTOs.add(orderItemResponseDTO);
				
		}
		
		orderResponseDTO.setOrderId(order.getOrderId());
		orderResponseDTO.setOrderItemResponseDTO(orderItemResponseDTOs);
		orderResponseDTO.setTotalPrice(order.getPrice());
		
		return orderResponseDTO;
	}

}
