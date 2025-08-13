package com.example.ecommerse.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;


import jakarta.validation.Valid;

import com.example.ecommerse.model.Product;
import com.example.ecommerse.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
	private ProductService productService;
	
	//Test flow
	//1) create a product - POST localhost:8080/api/products?categoryId=1
	//2) Get all product or get product by id = localhost:8080/api/products
	//3) Get all categories, or get category by id = localhost:8080/api/categories
	
	
	//localhost:8080/api/proucts?categoryId=1
	
	@PostMapping
	public Product addProduct(@RequestBody Product product, @RequestParam Long categoryId,@RequestParam List<Long> tagIds) {
		//now to create a new product i hava to specify the category ID - DTO
		//Temporary use RequestParam
		//Best Practice user proper DTO
		return productService.createProduct(product,categoryId,tagIds);
	}
	
	@GetMapping
	public List<Product> getAllProducts(){
		return productService.getAllProduct();
	}

	@GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

	@PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @Valid @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }


}
