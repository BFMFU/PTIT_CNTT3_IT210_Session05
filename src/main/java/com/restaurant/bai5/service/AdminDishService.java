package com.restaurant.bai5.service;

import com.restaurant.bai5.model.entity.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {

	private final List<Dish> dishes = new ArrayList<>();

	public AdminDishService() {
		dishes.add(new Dish(1L, "Phở bò", 50000, true));
		dishes.add(new Dish(2L, "Bún chả", 45000, false));
		dishes.add(new Dish(3L, "Cơm tấm", 40000, true));
	}

	public Dish findById(Long id) {
		return dishes.stream()
				       .filter(d -> d.getId().equals(id))
				       .findFirst()
				       .orElse(null);
	}
}