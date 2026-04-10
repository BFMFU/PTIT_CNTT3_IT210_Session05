package com.restaurant.bai4.controller;

import com.restaurant.bai4.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DishController {

	@Autowired
	private DishService dishService;

	@GetMapping("/bai2/dishes")
	public String getDishList(Model model) {
		model.addAttribute("dishes", dishService.getAllDishes());
		return "dish-list";
	}
}