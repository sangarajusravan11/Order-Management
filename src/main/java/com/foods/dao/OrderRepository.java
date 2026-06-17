package com.foods.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.foods.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer>{
	
	
}
