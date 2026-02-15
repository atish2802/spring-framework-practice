package com.springboot.jpa.Dao;

import org.springframework.data.repository.CrudRepository;

import com.springboot.jpa.entities.User;

public interface UserRepository extends CrudRepository<User, Integer> {
	
	

}
