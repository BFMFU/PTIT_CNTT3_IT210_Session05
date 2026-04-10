package com.restaurant.bai5.repository;

import com.restaurant.bai5.model.entity.Dish;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrderRepository {

	private final List<Dish> dishes = new ArrayList<>();

	public OrderRepository() {
		dishes.add(new Dish(1L, "Phở bò", 50000, true));
		dishes.add(new Dish(2L, "Bún chả", 45000, true));
	}

	public Dish findDishById(Long id) {
		return dishes.stream()
				       .filter(d -> d.getId().equals(id))
				       .findFirst()
				       .orElse(null);
	}
}