package com.example.ecommerse.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.ecommerse.reposiroty.*;
import com.example.ecommerse.model.Product;
import java.util.List;
import java.util.Set;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private CategoryService categoryService;
	
	@Autowired
	private TagService tagService;

	
	
	
	//Create
	//Add parameter categoryId so that i can retrieve the category
	public Product createProduct(Product product,Long CategoryId, List<Long> tagIds) {
		
		//When create a new product , will get the category
		//and set it to the product
		product.setCategory(categoryService.get(CategoryId));
		product.setTags(Set.copyOf(tagService.getByIds(tagIds)));
		return productRepository.save(product);
	}
	
	
	//Read
	public List<Product> getAllProduct(){
		return productRepository.findAll();
		
	}
	
	
	
	
	//Update
	
	 public Product getProductById(Long id) {
		 return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
	    }

	 

		 
	public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id);
        existing.setName(updatedProduct.getName());
        existing.setPrice(updatedProduct.getPrice());
        existing.setQuantity(updatedProduct.getQuantity());
        return productRepository.save(existing);
    }

	
	
	
	//Delete
	public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        productRepository.deleteById(id);
    }


}
