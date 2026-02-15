package com.springboot.jpa;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.springboot.jpa.entity.User;
import com.springboot.jpa.repo.UserRepo;

@SpringBootApplication
public class SpringDataJpa2Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringDataJpa2Application.class, args);
		
		UserRepo userRepo = context.getBean(UserRepo.class);
		
//		User user1 = new User();
//		
//		user1.setName("Atish");
//		user1.setCity("Vapi");
//		user1.setAbout("Good to have knowledge about Spring Data JPA");
//		
//		User user2 = new User();
//		
//		user2.setName("Sahil");
//		user2.setCity("Mumbai");
//		user2.setAbout("This is my frist JPA programm");
//		
//		
//		userRepo.save(user1);
//		userRepo.save(user2);
//		
//		System.out.println("All data saved successfully !");
//		
//		 
//		//Getting data from database
//		
//		System.out.println("*******All Users******");
//		List<User> users  =userRepo.findAll();
//			users.forEach(System.out::println);
//			
//			
//			// Find by ID
//			
//			Optional<User> optional = userRepo.findById(1);
//			
//			if(optional.isPresent()) {
//				User user = optional.get();
//				System.out.println(user);
//			}else {
//				System.out.println("User not found !");
//			}
//		
//			
//			
//		// Update user 
//		System.out.println("Update User");
//			
//		User updateUser = userRepo.findById(1).get();
//		
//		updateUser.setAbout("Juniour Java Devloper");
//		userRepo.save(updateUser);
//		
//		System.out.println("User data updated !");
//		
//		
//		//Delete User 
//		
//		System.out.println("User Deletion id = 2");
//		
//		userRepo.deleteById(2);
//		
//		System.out.println("User Deleted");
//		
//		
//		// count Users 
//		
//		System.out.println("Total users are ");
//		
//		long count = userRepo.count();
//		
//		System.out.println("\n Total Users are :" + count);
//		
		
		System.out.println("find by name :");
		List<User> usersByName = userRepo.findByName("Atish");
		usersByName.forEach(System.out::println);
		
		
		System.out.println("\n********* Find By City *********");
		List<User> usersByCity = userRepo.findByCity("Vapi");
		usersByCity.forEach(System.out::println);
		
		
		System.out.println("\n********* Find By Name And City *********");
		List<User> usersByNameAndCity = userRepo.findByNameAndCity("Atish", "Vapi");
		usersByNameAndCity.forEach(System.out::println);
		
		
		
		System.out.println("\n********* Find By Name Containing 'At' *********");
		List<User> usersContaining = userRepo.findByNameContaining("At");
		usersContaining.forEach(System.out::println);
		
		System.out.println("\n********* Find By Name Containing 'V' *********");
		List<User> findByCityStartingWith = userRepo.findByNameContaining("V");
		usersContaining.forEach(System.out::println);
		
		
		//JPQL Query
		System.out.println("\n********* getUsersByCity('Vapi') *********");
		List<User> usersByCityJPQL = userRepo.getUserByCity("Vapi");
		usersByCityJPQL.forEach(System.out::println);
		
		System.out.println("\n********* getUsers *********");
		List<Object[]> usersName = userRepo.getUsersName();
		for(Object[] obj : usersName) {
			System.out.println("name : " + obj[0] );
		}
		
		System.out.println("getUser Native ");
		List<User> userNative = userRepo.getAllUserNative();
		userNative.forEach(System.out::println);
		
	}

}
