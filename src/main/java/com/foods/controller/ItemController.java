package com.foods.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foods.dto.AddItemRequestDTO;
import com.foods.dto.ItemResponseDTO;
import com.foods.dto.UpdateItemRequestDTO;
import com.foods.dto.UpdateRatingDTO;
import com.foods.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {
	@Autowired
	ItemService itemService;
	
     private static final Logger log = LoggerFactory.getLogger(ItemController.class);
	
	@PostMapping("/add")
	public ResponseEntity<ItemResponseDTO> addItem(@RequestBody AddItemRequestDTO addItemRequestDTO){
		log.trace("Request received for add item in Item Controller");
		
		log.debug("Received ItemResponseDTO "+ addItemRequestDTO);
		
		log.trace("Calling Service from Item Controller");
		
		ItemResponseDTO itemResponseDTO = itemService.addItem(addItemRequestDTO);
		log.trace("Sending response for add item from Item Controller");
		log.trace("Sending Response for add item from Item Controller");
		log.info("Returning item response dto - {} from item controller",itemResponseDTO);
		return new ResponseEntity<>(itemResponseDTO,HttpStatus.CREATED);
	}
	
	// /items 
	@GetMapping
	public ResponseEntity<List<ItemResponseDTO>> getAllItems(){
	   List<ItemResponseDTO> items = itemService.getAllItems();
	   return new ResponseEntity(items,HttpStatus.OK);
	}
	
	@GetMapping("/{itemId}")
	public ResponseEntity<ItemResponseDTO> getItem(@PathVariable int itemId){
		 ItemResponseDTO itemById = itemService.getItemById(itemId);
		 return ResponseEntity.ok(itemById);
	}
	
	@GetMapping("/byDiscount")
	public List<ItemResponseDTO> getItemsByDiscountGreaterThan(@RequestParam(name="discount", required = false)  Double  discount){
		
		return itemService.getItemsByDiscounts(discount);
	}
	
	@DeleteMapping("/delete/{itemId}")
	public String deleteItem(@PathVariable int itemId){
		 return itemService.deleteItem(itemId);
	}
	

	@PutMapping("/update/{id}")
	public ItemResponseDTO updateItem(@PathVariable int id,@RequestBody UpdateItemRequestDTO updateItemRequestDTO){
		return itemService.updateItem(id, updateItemRequestDTO);
	}
	
	@PutMapping("/rating")
	public ResponseEntity<ItemResponseDTO> updateRating(@RequestBody UpdateRatingDTO updateRatingDTO){
		 ItemResponseDTO updateRating = itemService.updateRating(updateRatingDTO);
		 return new ResponseEntity<>(updateRating,HttpStatus.BAD_REQUEST);
	}
	
}
