package com.springboot.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.restapi.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{

}
