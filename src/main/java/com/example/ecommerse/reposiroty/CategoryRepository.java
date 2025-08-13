package com.example.ecommerse.reposiroty;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerse.model.Category;

public interface CategoryRepository extends JpaRepository<Category,Long>{

}
