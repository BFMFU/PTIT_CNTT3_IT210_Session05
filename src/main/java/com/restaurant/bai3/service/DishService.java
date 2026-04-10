package com.restaurant.bai3.service;

import com.restaurant.bai3.model.entity.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

	public List<Dish> getAllDishes() {
		List<Dish> list = new ArrayList<>();

		list.add(new Dish(1L, "Phở bò", 50000, true));
		list.add(new Dish(2L, "Bún chả", 45000, false));
		list.add(new Dish(3L, "Cơm tấm", 40000, true));

		return list;
	}
}