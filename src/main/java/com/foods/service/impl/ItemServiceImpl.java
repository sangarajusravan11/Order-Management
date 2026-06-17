package com.foods.service.impl;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foods.controller.ItemController;
import com.foods.dao.ItemRepository;
import com.foods.dto.AddItemRequestDTO;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.UpdateItemRequestDTO;
import com.foods.dto.UpdateRatingDTO;
import com.foods.exceptions.InvalidRatingException;
import com.foods.exceptions.ItemNotFoundException;
import com.foods.model.Item;
import com.foods.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService{
	
	@Autowired
	ItemRepository itemRepository;
	
	 private static final Logger log = LoggerFactory.getLogger(ItemServiceImpl.class);

	@Override
	public ItemResponseDTO addItem(AddItemRequestDTO addItemRequestDTO) {
		
		log.trace("Entered add Item method in ItemService");
		Item item = new Item();
		
		log.trace("Started copying addItemRequestDTO into Item Object");
		
		item.setItemName(addItemRequestDTO.getItemName());
		item.setPrice(addItemRequestDTO.getPrice());
		item.setStockQuantity(addItemRequestDTO.getStockQuantity());
		item.setDiscount(addItemRequestDTO.getDiscount());
		item.setRating(0);
		
		log.debug("Built item object from item request dto , Item - {}",item);
		log.debug("Saving Item into repository");
	
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDTO response = new ItemResponseDTO();
		
		log.info("Saved Item : {}", savedItem);
		
		log.trace("Started converting item object to item respoonse dto");
		
//		response.setItemId(savedItem.getItemId());
//		this is replaced by 
		BeanUtils.copyProperties(savedItem, response);
		log.info("returning final saved item response dto - {}",response);
		log.trace("returning back from add item method in item service");
		return response;
	}

	@Override
	public List<ItemResponseDTO> getAllItems() {
		
		List<Item> allItems = itemRepository.findAll();
		
		List<ItemResponseDTO> list = allItems.stream()
											.map( item -> {
												ItemResponseDTO dto = new ItemResponseDTO();
												BeanUtils.copyProperties(item, dto);
												return dto;
											})
											.toList();								
									
		return list;
	}

	public ItemResponseDTO getItemById(int itemId) {
		
		Item item = itemRepository.findById(itemId).orElseThrow( () -> new ItemNotFoundException("Item Not Founf With Id : "+itemId));
		ItemResponseDTO dto = new ItemResponseDTO();
		BeanUtils.copyProperties(item, dto);
		return dto;
	}

	@Override
	public List<ItemResponseDTO> getItemsByDiscounts(Double discount) {
		
		List<Item> itemsList = itemRepository.findAll();
		
		if(discount == null){
			return  itemsList
					.stream()
					.map( item -> {
					ItemResponseDTO dto = new ItemResponseDTO();
					BeanUtils.copyProperties(item, dto);
					return dto;
				})
				.toList();	
			
		}
		List<ItemResponseDTO> dlist = itemsList.stream()
				.filter(item -> item.getDiscount() > discount)
				.map( item -> {
					ItemResponseDTO dto = new ItemResponseDTO();
					BeanUtils.copyProperties(item, dto);
					return dto;
				})
				.toList();								
		
		
		return dlist;
	}

	@Override
	public String deleteItem(int id) {
		itemRepository.deleteById(id);
		
		return "Deleted Item With Id : "+id;
	}

	@Override
	public ItemResponseDTO updateItem(int id, UpdateItemRequestDTO updateItemRequestDTO) {
		
		Item item = itemRepository.findById(id).get();
		
		BeanUtils.copyProperties(updateItemRequestDTO, item);
		
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDTO itemResponseDTO=new ItemResponseDTO();
		BeanUtils.copyProperties(savedItem, itemResponseDTO);
		
		return itemResponseDTO;
	}

	@Override
	public ItemResponseDTO updateRating(UpdateRatingDTO updateRatingDTO) {
		if(updateRatingDTO.getRating() < 0 || updateRatingDTO.getRating() > 5){
			throw new InvalidRatingException("Rating should be between 0 and 5");
		}
		int itemId= itemRepository.updaterating(updateRatingDTO.getItemId(), updateRatingDTO.getRating());
		Item item = itemRepository.findById(itemId).get();
		
		ItemResponseDTO itemResponseDTO=new ItemResponseDTO();
		BeanUtils.copyProperties(item, itemResponseDTO);
		return itemResponseDTO;
	}
	
	

	
	
	
}
