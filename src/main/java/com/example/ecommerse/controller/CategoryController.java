package com.example.ecommerse.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerse.model.Category;
import com.example.ecommerse.service.CategoryService;

@RestController
@RequestMapping("/api/categories")

public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	
	//Get All
	
	
	
	
	//Create Method
	@PostMapping
	public Category create(@RequestBody Category category) {
		return categoryService.create(category);
	}
	
	
	//Get by Id
	@GetMapping("/{id}")
	public Category getCategory(@PathVariable Long id) {
		return categoryService.get(id);
	}

}
