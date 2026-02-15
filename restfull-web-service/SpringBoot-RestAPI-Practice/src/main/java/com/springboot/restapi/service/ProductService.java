package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import com.springboot.restapi.entity.Product;

public interface ProductService {
	
	Product createProduct(Product p);
	List<Product> getAllProducts();
	Optional<Product> getById(int id);
	
	Product updateProduct(int id , Product newProduct);
	
	void deleteProduct(int id);
	
	
}
