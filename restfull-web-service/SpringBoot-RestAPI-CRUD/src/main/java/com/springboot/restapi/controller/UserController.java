package com.springboot.restapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.restapi.entity.User;
import com.springboot.restapi.service.UserService;

@RestController

public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/user")
	public User addUsers(@RequestBody User user) {
		
		User userCreate = userService.createUser(user);
		return userCreate;
	}

	@GetMapping("/user")
	public List<User> getAllUsersDetails(){
		
		List<User> getAll = userService.getAllUser();
				return getAll;
	}
	
	@GetMapping("/user/{id}")
	public ResponseEntity<User> getUserDetails(@PathVariable int id) {
		User user = userService.getUser(id).orElse(null);
		if(user != null) {
			return ResponseEntity.ok().body(user);
			
		}else {
			
		return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/user/{id}")
	public ResponseEntity<User> updateUser(@PathVariable int id , @RequestBody User user) {
		User updateUser = userService.updateUser(id, user);
		if(updateUser != null) {
			return ResponseEntity.ok(updateUser);
		}else {
		return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/user/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable int id) {
		userService.deleteUser(id);
		
		return ResponseEntity.noContent().build();
		
	}
}
