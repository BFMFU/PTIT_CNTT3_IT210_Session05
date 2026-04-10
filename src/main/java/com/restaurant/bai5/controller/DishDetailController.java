package com.restaurant.bai5.controller;

import com.restaurant.bai5.model.entity.Dish;
import com.restaurant.bai5.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DishDetailController {

	@Autowired
	private OrderService orderService;

	@GetMapping("/bai5/order/{id}")
	public String showOrderPage(@PathVariable Long id, Model model) {

		Dish dish = orderService.getDish(id);

		// Không tồn tại
		if (dish == null) {
			model.addAttribute("errorMessage", "Món ăn không tồn tại!");
			return "redirect:/bai2/dishes";
		}

		model.addAttribute("dish", dish);
		return "order-page";
	}

	@PostMapping("/bai5/order")
	public String submitOrder(@RequestParam Long id,
	                          @RequestParam int quantity,
	                          Model model) {

		Dish dish = orderService.getDish(id);

		if (dish == null) {
			model.addAttribute("errorMessage", "Món ăn không tồn tại!");
			return "redirect:/bai2/dishes";
		}

		double total = orderService.calculateTotal(dish, quantity);

		model.addAttribute("dish", dish);
		model.addAttribute("quantity", quantity);
		model.addAttribute("total", total);

		return "order-result";
	}
}