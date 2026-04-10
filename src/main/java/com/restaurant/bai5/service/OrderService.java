package com.restaurant.bai5.service;

import com.restaurant.bai5.model.entity.Dish;
import com.restaurant.bai5.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

	@Autowired
	private OrderRepository repository;

	public Dish getDish(Long id) {
		return repository.findDishById(id);
	}

	public double calculateTotal(Dish dish, int quantity) {
		return dish.getPrice() * quantity;
	}
}