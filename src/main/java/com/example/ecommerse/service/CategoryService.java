package com.example.ecommerse.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerse.model.Category;
import com.example.ecommerse.reposiroty.CategoryRepository;

@Service
public class CategoryService {
	@Autowired
	private CategoryRepository categoryRepository;
	
	
	//create
	public Category create(Category category) {
        return categoryRepository.save(category);
    }

	
	//get by id
	public Category get(Long id) {
		//findById return Optional<Category>
		//Safe way to indicate that the return data type can either be Category or null
        return categoryRepository.findById(id)
        		//if it is null we throw an error -> we should return error message in Controller
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

	//Get All
	public List<Category> getAll() {
        return categoryRepository.findAll();
    }


}
