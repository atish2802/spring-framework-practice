package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.restapi.entity.Product;
import com.springboot.restapi.repository.ProductRepo;

@Service
public class ProductServiceImpl  implements ProductService{
	
	@Autowired
	ProductRepo productrepo;

	@Override
	public Product createProduct(Product p) {
		
		Product save = productrepo.save(p);
		return save;
	}

	@Override
	public List<Product> getAllProducts() {
		List<Product> all = productrepo.findAll();
		return all;
	}

	@Override
	public Optional<Product> getById(int id) {
		Optional<Product> byId = productrepo.findById(id);
		return byId;
	}

	@Override
	public Product updateProduct(int id, Product newProduct) {
		Product existing = productrepo.findById(id).orElseThrow(() -> new RuntimeException("Product not Found"));
		
		existing.setName(newProduct.getName());
		existing.setPrice(newProduct.getPrice());
		return productrepo.save(existing);
	}

	@Override
	public void deleteProduct(int id) {
		
		productrepo.deleteById(id);;
		
	}

}
