package com.example.ecommerse.reposiroty;
import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerse.model.Product;

//My Repository will get all the functions from JpaRepository
//The first argument inside <>will be your Entity name
//The second argument inside<> will be the ID Data Type
//The theory term is Generic (can refer to book as well)
public interface ProductRepository extends JpaRepository<Product,Long>{
	
	List<Product> findByName(String name);

}
