package com.foods.service;

import java.util.List;

import com.foods.dto.AddItemRequestDTO;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.UpdateItemRequestDTO;
import com.foods.dto.UpdateRatingDTO;

public interface ItemService {
	
	public ItemResponseDTO addItem(AddItemRequestDTO addItemRequestDTO);
	
	public List<ItemResponseDTO> getAllItems();
	
	public ItemResponseDTO getItemById(int itemId);

	public List<ItemResponseDTO> getItemsByDiscounts(Double discount);
	
	public String deleteItem(int id);
	
	public ItemResponseDTO updateItem(int id,UpdateItemRequestDTO updateItemRequestDTO);
	
	public ItemResponseDTO updateRating(UpdateRatingDTO updateRatingDTO);
	
}
