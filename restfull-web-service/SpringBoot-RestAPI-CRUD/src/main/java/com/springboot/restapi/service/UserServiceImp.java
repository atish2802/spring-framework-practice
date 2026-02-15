package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.restapi.entity.User;
import com.springboot.restapi.repository.UserRepo;

@Service
public class UserServiceImp implements UserService{
	
	@Autowired
	private UserRepo userRepo;
	
	@Override
	public User createUser(User user) {
		User saveUser = userRepo.save( user );
		return saveUser;
	}



	@Override
	public List<User> getAllUser() {
		List<User> all = userRepo.findAll();
		return all;
	}



	@Override
	public Optional<User> getUser(int id) {
		Optional<User> byId = userRepo.findById(id);
		return byId;
		
	}

	
	@Override
	public User updateUser(int id, User newUser) {
		User userData = userRepo.findById(id).orElse(null);
		
		if(userData != null) {
			
			return userRepo.save(newUser);
			
		}else {
			 throw new RuntimeException("User not Found with id :" + id);
		}
		
	}
	
	@Override
	public void deleteUser(int id) {
		userRepo.deleteById(id);
		
	}
	
}
