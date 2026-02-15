package com.springboot.jpa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.jpa.entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
}
