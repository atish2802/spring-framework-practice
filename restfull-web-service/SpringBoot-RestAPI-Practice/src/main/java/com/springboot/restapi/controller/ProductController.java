package com.springboot.restapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.restapi.entity.Product;
import com.springboot.restapi.service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@PostMapping("/product")
	public Product createProduct(@RequestBody Product p) {
		
		Product createProduct = productService.createProduct(p);
		
		return createProduct;
	}
	
	@GetMapping("/product")
	public List<Product> getAllProduct(){
	 List<Product> allProducts = productService.getAllProducts();
	 
	 return allProducts;
	}

	@GetMapping("/product/{id}")
	public Optional<Product> getById( @PathVariable int id) {
		
		Optional<Product> byId = productService.getById(id);
		return byId;
		
	}
	
	@PutMapping("/product/{id}")
	public Product updateProduct(@PathVariable int id , @RequestBody Product p) {
		Product updateProduct = productService.updateProduct(id, p);
		return updateProduct;
	}
	
	@DeleteMapping("/product/{id}")
	public void deleteProduct(@PathVariable int id) {
		productService.deleteProduct(id);
	}
}
