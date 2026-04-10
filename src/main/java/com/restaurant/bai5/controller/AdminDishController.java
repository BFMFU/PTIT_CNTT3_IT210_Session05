package com.restaurant.bai5.controller;

import com.restaurant.bai5.model.entity.Dish;
import com.restaurant.bai5.service.AdminDishService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminDishController {

	@Autowired
	private AdminDishService dishService;

	// GET: mở form chỉnh sửa
	@GetMapping("/bai3/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {

		Dish dish = dishService.findById(id);

		// Không tìm thấy
		if (dish == null) {
			model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
			return "redirect:/bai2/dishes";
		}

		// Tìm thấy
		model.addAttribute("dish", dish);
		return "edit-dish";
	}
}