package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import com.springboot.restapi.entity.User;

public interface UserService {
	
	public User createUser(User user);
	public List<User> getAllUser();
	public Optional<User> getUser(int id);
	public User updateUser(int id , User user );
	public void deleteUser(int id);

}
